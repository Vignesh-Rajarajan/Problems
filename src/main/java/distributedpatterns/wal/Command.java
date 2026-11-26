package distributedpatterns.wal;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public interface Command {
    int SetValueType = 1;
    int WriteBatchType = 2;

    void serialize(DataOutputStream os) throws IOException;

    default byte[] serialize() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (DataOutputStream dos = new DataOutputStream(baos)) {
            serialize(dos);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return baos.toByteArray();
    }
}