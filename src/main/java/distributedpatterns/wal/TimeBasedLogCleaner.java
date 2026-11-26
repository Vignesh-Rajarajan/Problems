package distributedpatterns.wal;

import java.util.ArrayList;
import java.util.List;

public class TimeBasedLogCleaner extends LogCleaner {

    public TimeBasedLogCleaner(WriteAheadLog wal, Config config) {
        super(wal, config);
    }

    @Override
    protected List<WALSegment> getSegmentsToBeDeleted() {
        return getSegmentsPast(config.getLogMaxDurationMs());
    }

    private List<WALSegment> getSegmentsPast(Long logMaxDurationMs) {
        long now = System.currentTimeMillis();
        List<WALSegment> markedForDeletion = new ArrayList<>();
        List<WALSegment> sortedSavedSegments = wal.getSortedSavedSegments();
        for (WALSegment sortedSavedSegment : sortedSavedSegments) {
            Long lastTimestamp = sortedSavedSegment.getLastLogEntryTimestamp();
            if (timeElapsedSince(now, lastTimestamp) > logMaxDurationMs) {
                markedForDeletion.add(sortedSavedSegment);
            }
        }
        return markedForDeletion;
    }

    private long timeElapsedSince(long now, long lastLogEntryTimestamp) {
        return now - lastLogEntryTimestamp;
    }
}