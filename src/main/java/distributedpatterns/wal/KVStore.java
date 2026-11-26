package distributedpatterns.wal;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KVStore {
    private Map<String, String> kv = new HashMap<>();
    private WriteAheadLog wal;
    private Config config;

    public KVStore(Config config) {
        this.config = config;
        this.wal = WriteAheadLog.openWAL(config);
        this.applyLog();
    }

    public String get(String key) {
        return kv.get(key);
    }

    public void put(String key, String value) {
        appendLog(key, value);
        kv.put(key, value);
    }

    public void put(WriteBatch batch) {
        appendLog(batch);
        kv.putAll(batch.getKv());
    }

    private Long appendLog(String key, String value) {
        return wal.writeEntry(new WALEntry(null, new SetValueCommand(key, value).serialize(), EntryType.DATA, System.currentTimeMillis()));
    }

    private Long appendLog(WriteBatch batch) {
        return wal.writeEntry(new WALEntry(null, new WriteBatchCommand(batch).serialize(), EntryType.DATA, System.currentTimeMillis()));
    }

    public void applyLog() {
        List<WALEntry> walEntries = wal.readAll();
        applyEntries(walEntries);
        applyBatchLogEntries(walEntries);
    }

    private void applyEntries(List<WALEntry> walEntries) {
        for (WALEntry walEntry : walEntries) {
            Command command = deserialize(walEntry);
            if (command instanceof SetValueCommand) {
                SetValueCommand setValueCommand = (SetValueCommand) command;
                kv.put(setValueCommand.getKey(), setValueCommand.getValue());
            }
        }
    }

    private void applyBatchLogEntries(List<WALEntry> walEntries) {
        for (WALEntry walEntry : walEntries) {
            Command command = deserialize(walEntry);
            if (command instanceof WriteBatchCommand) {
                WriteBatchCommand batchCommand = (WriteBatchCommand) command;
                WriteBatch batch = batchCommand.getBatch();
                kv.putAll(batch.getKv());
            }
        }
    }

    public SnapShot takeSnapshot() {
        Long snapShotTakenAtLogIndex = wal.getLastLogIndex();
        return new SnapShot(serializeState(kv), snapShotTakenAtLogIndex);
    }

    private byte[] serializeState(Map<String, String> kv) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);
            dos.writeInt(kv.size());
            for (Map.Entry<String, String> entry : kv.entrySet()) {
                dos.writeUTF(entry.getKey());
                dos.writeUTF(entry.getValue());
            }
            dos.flush();
            return baos.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Command deserialize(WALEntry walEntry) {
        ByteArrayInputStream bais = new ByteArrayInputStream(walEntry.getData());
        DataInputStream dis = new DataInputStream(bais);
        try {
            int commandType = dis.readInt();
            switch (commandType) {
                case Command.SetValueType:
                    return SetValueCommand.deserialize(dis);
                case Command.WriteBatchType:
                    return WriteBatchCommand.deserialize(dis);
                default:
                    throw new IllegalArgumentException("Unknown command type: " + commandType);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        wal.close();
    }
}