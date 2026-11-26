package distributedpatterns.wal;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.DataInputStream;
import java.util.Map;

public class WriteBatchCommand implements Command {
    final WriteBatch batch;

    public WriteBatchCommand(WriteBatch batch) {
        this.batch = batch;
    }

    @Override
    public void serialize(DataOutputStream os) throws IOException {
        os.writeInt(Command.WriteBatchType);
        os.writeInt(batch.getKv().size());
        for (Map.Entry<String, String> entry : batch.getKv().entrySet()) {
            os.writeUTF(entry.getKey());
            os.writeUTF(entry.getValue());
        }
    }

    public static WriteBatchCommand deserialize(InputStream is) {
        try {
            var dataInputStream = new DataInputStream(is);
            WriteBatch batch = new WriteBatch();
            int size = dataInputStream.readInt();
            for (int i = 0; i < size; i++) {
                String key = dataInputStream.readUTF();
                String value = dataInputStream.readUTF();
                batch.put(key, value);
            }
            return new WriteBatchCommand(batch);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public WriteBatch getBatch() {
        return batch;
    }
}