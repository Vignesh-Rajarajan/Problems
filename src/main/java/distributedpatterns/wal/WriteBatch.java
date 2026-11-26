package distributedpatterns.wal;

import java.util.HashMap;
import java.util.Map;

public class WriteBatch {
    Map<String, String> kv = new HashMap<>();

    public void put(String key, String value) {
        kv.put(key, value);
    }

    public Map<String, String> getKv() {
        return kv;
    }
}