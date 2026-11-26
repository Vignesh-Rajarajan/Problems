package distributedpatterns.wal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class LogCleaner {
    protected final WriteAheadLog wal;
    protected final Config config;
    private final ScheduledExecutorService singleThreadedExecutor;

    public LogCleaner(WriteAheadLog wal, Config config) {
        this.wal = wal;
        this.config = config;
        this.singleThreadedExecutor = Executors.newSingleThreadScheduledExecutor();
    }

    public void startup() {
        scheduleLogCleaning();
    }

    public void shutdown() {
        singleThreadedExecutor.shutdown();
    }

    private void scheduleLogCleaning() {
        singleThreadedExecutor.schedule(() -> {
            cleanLogs();
            scheduleLogCleaning();
        }, config.getCleanTaskIntervalMs(), TimeUnit.MILLISECONDS);
    }

    public void cleanLogs() {
        List<WALSegment> segmentsTobeDeleted = getSegmentsToBeDeleted();
        for (WALSegment walSegment : segmentsTobeDeleted) {
            wal.removeAndDeleteSegment(walSegment);
        }
    }

    protected abstract List<WALSegment> getSegmentsToBeDeleted();
}