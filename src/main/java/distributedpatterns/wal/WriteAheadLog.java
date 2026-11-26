package distributedpatterns.wal;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WriteAheadLog {
    private final Config config;
    private WALSegment openSegment;
    final List<WALSegment> sortedSavedSegments = new ArrayList<>();
    private long entryIndex = 0;
    private final LogCleaner logCleaner;

    private WriteAheadLog(Config config) {
        this.config = config;
        this.logCleaner = createLogCleaner(config);
    }

    private LogCleaner createLogCleaner(Config config) {
        if (config.getLogMaxDurationMs() > 0) {
            return new TimeBasedLogCleaner(this, config);
        }
        return new SnapshotBasedLogCleaner(this, config);
    }

    public static WriteAheadLog openWAL(Config config) {
        WriteAheadLog wal = new WriteAheadLog(config);
        wal.openSegment = WALSegment.open(0, config.getWalDir());
        wal.recoverSegments();
        wal.logCleaner.startup();
        return wal;
    }

    private void recoverSegments() {
        File dir = new File(config.getWalDir());
        if (!dir.exists()) return;
        File[] files = dir.listFiles((d, name) -> name.startsWith(WALSegment.logPrefix) && name.endsWith(WALSegment.logSuffix));
        if (files == null) return;
        List<WALSegment> segments = new ArrayList<>();
        long maxBaseOffset = 0;
        for (File file : files) {
            Long baseOffset = WALSegment.getBaseOffsetFromFileName(file.getName());
            if (baseOffset != null && baseOffset >= 0) {
                WALSegment segment = WALSegment.open(baseOffset, config.getWalDir());
                if (baseOffset > 0) {
                    segments.add(segment);
                }
                maxBaseOffset = Math.max(maxBaseOffset, segment.getLastLogEntryIndex());
            }
        }
        Collections.sort(segments, (a, b) -> Long.compare(a.getBaseOffset(), b.getBaseOffset()));
        sortedSavedSegments.addAll(segments);
        if (!segments.isEmpty()) {
            entryIndex = maxBaseOffset + 1;
            openSegment = WALSegment.open(entryIndex, config.getWalDir());
        }
    }

    public Long writeEntry(WALEntry entry) {
        maybeRoll();
        long currentIndex = entryIndex++;
        WALEntry indexedEntry = new WALEntry(currentIndex, entry.getData(), entry.getEntryType(), entry.getTimeStamp());
        return openSegment.writeEntry(indexedEntry);
    }

    private void maybeRoll() {
        if (openSegment.size() >= config.getMaxLogSize()) {
            openSegment.flush();
            sortedSavedSegments.add(openSegment);
            long lastId = openSegment.getLastLogEntryIndex();
            openSegment = WALSegment.open(lastId + 1, config.getWalDir());
        }
    }

    public Long getLastLogIndex() {
        if (openSegment != null) {
            return openSegment.getLastLogEntryIndex();
        }
        if (!sortedSavedSegments.isEmpty()) {
            return sortedSavedSegments.get(sortedSavedSegments.size() - 1).getLastLogEntryIndex();
        }
        return 0L;
    }

    public void removeAndDeleteSegment(WALSegment segment) {
        sortedSavedSegments.remove(segment);
        segment.close();
        segment.delete();
    }

    public List<WALSegment> getSortedSavedSegments() {
        return new ArrayList<>(sortedSavedSegments);
    }

    public List<WALEntry> readAll() {
        List<WALEntry> allEntries = new ArrayList<>();
        for (WALSegment segment : sortedSavedSegments) {
            allEntries.addAll(segment.readAll());
        }
        allEntries.addAll(openSegment.readAll());
        return allEntries;
    }

    public List<WALEntry> readFrom(Long startIndex) {
        List<WALSegment> segments = getAllSegmentsContainingLogGreaterThan(startIndex);
        return readWalEntriesFrom(startIndex, segments);
    }

    private List<WALSegment> getAllSegmentsContainingLogGreaterThan(Long startIndex) {
        List<WALSegment> segments = new ArrayList<>();
        for (int i = sortedSavedSegments.size() - 1; i >= 0; i--) {
            WALSegment walSegment = sortedSavedSegments.get(i);
            segments.add(walSegment);
            if (walSegment.getBaseOffset() <= startIndex) {
                break;
            }
        }
        if (openSegment.getBaseOffset() <= startIndex) {
            segments.add(openSegment);
        }
        Collections.sort(segments, (a, b) -> Long.compare(a.getBaseOffset(), b.getBaseOffset()));
        return segments;
    }

    private List<WALEntry> readWalEntriesFrom(Long startIndex, List<WALSegment> segments) {
        List<WALEntry> entries = new ArrayList<>();
        for (WALSegment segment : segments) {
            entries.addAll(segment.readFrom(startIndex));
        }
        return entries;
    }

    public void close() {
        logCleaner.shutdown();
        for (WALSegment segment : sortedSavedSegments) {
            segment.close();
        }
        openSegment.close();
    }
}