package distributedpatterns.wal;

public class Config {
    private final String walDir;
    private final long maxLogSize;
    private final long cleanTaskIntervalMs;
    private final long logMaxDurationMs;

    public Config(String walDir) {
        this(walDir, 1024 * 1024, 30000, 60 * 60 * 1000L);
    }

    public Config(String walDir, long maxLogSize) {
        this(walDir, maxLogSize, 30000, 60 * 60 * 1000L);
    }

    public Config(String walDir, long maxLogSize, long cleanTaskIntervalMs, long logMaxDurationMs) {
        this.walDir = walDir;
        this.maxLogSize = maxLogSize;
        this.cleanTaskIntervalMs = cleanTaskIntervalMs;
        this.logMaxDurationMs = logMaxDurationMs;
    }

    public String getWalDir() {
        return walDir;
    }

    public long getMaxLogSize() {
        return maxLogSize;
    }

    public long getCleanTaskIntervalMs() {
        return cleanTaskIntervalMs;
    }

    public long getLogMaxDurationMs() {
        return logMaxDurationMs;
    }
}