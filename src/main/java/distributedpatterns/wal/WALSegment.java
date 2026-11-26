package distributedpatterns.wal;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class WALSegment {
    static final String logPrefix = "wal";
    static final String logSuffix = ".log";

    private final File file;
    private final long baseOffset;
    private DataOutputStream outputStream;
    private long lastLogEntryIndex;
    private long lastLogEntryTimestamp;
    private int fileSize;

    private WALSegment(File file, long baseOffset) {
        this.file = file;
        this.baseOffset = baseOffset;
        this.lastLogEntryIndex = baseOffset;
        this.fileSize = 0;
    }

    public static WALSegment open(long startIndex, String walDir) {
        String fileName = createFileName(startIndex);
        File dir = new File(walDir);
        dir.mkdirs();
        File file = new File(dir, fileName);
        WALSegment segment = new WALSegment(file, startIndex);
        try {
            segment.outputStream = new DataOutputStream(
                    new BufferedOutputStream(new FileOutputStream(file, true)));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return segment;
    }

    public Long writeEntry(WALEntry entry) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream tempDos = new DataOutputStream(baos);
            tempDos.writeLong(entry.getEntryIndex());
            tempDos.writeInt(entry.getEntryType().getValue());
            tempDos.writeLong(entry.getTimeStamp());
            tempDos.writeInt(entry.getData().length);
            tempDos.write(entry.getData());
            tempDos.flush();

            byte[] entryBytes = baos.toByteArray();
            outputStream.write(entryBytes);
            outputStream.flush();

            fileSize += entryBytes.length;
            lastLogEntryIndex = entry.getEntryIndex();
            lastLogEntryTimestamp = entry.getTimeStamp();
            return entry.getEntryIndex();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<WALEntry> readAll() {
        List<WALEntry> entries = new ArrayList<>();
        if (!file.exists()) {
            return entries;
        }
        try (DataInputStream is = new DataInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            while (true) {
                try {
                    long index = is.readLong();
                    int entryTypeValue = is.readInt();
                    EntryType entryType = EntryType.fromValue(entryTypeValue);
                    long timestamp = is.readLong();
                    int dataLength = is.readInt();
                    byte[] data = new byte[dataLength];
                    is.readFully(data);
                    entries.add(new WALEntry(index, data, entryType, timestamp));
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return entries;
    }

    public List<WALEntry> readFrom(long startIndex) {
        List<WALEntry> allEntries = readAll();
        List<WALEntry> filtered = new ArrayList<>();
        for (WALEntry entry : allEntries) {
            if (entry.getEntryIndex() >= startIndex) {
                filtered.add(entry);
            }
        }
        return filtered;
    }

    public void flush() {
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try {
            outputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete() {
        if (file.exists()) {
            file.delete();
        }
    }

    public int size() {
        return fileSize;
    }

    public long getBaseOffset() {
        return baseOffset;
    }

    public long getLastLogEntryIndex() {
        return lastLogEntryIndex;
    }

    public long getLastLogEntryTimestamp() {
        return lastLogEntryTimestamp;
    }

    public static String createFileName(Long startIndex) {
        return logPrefix + "_" + startIndex + logSuffix;
    }

    public static Long getBaseOffsetFromFileName(String fileName) {
        String[] nameAndSuffix = fileName.split(logSuffix);
        String[] prefixAndOffset = nameAndSuffix[0].split("_");
        if (prefixAndOffset[0].equals(logPrefix))
            return Long.parseLong(prefixAndOffset[1]);
        return -1L;
    }
}