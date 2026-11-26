package distributedpatterns.wal;

import java.util.ArrayList;
import java.util.List;

public class SnapshotBasedLogCleaner extends LogCleaner {
    private long snapshotIndex;

    public SnapshotBasedLogCleaner(WriteAheadLog wal, Config config) {
        super(wal, config);
        this.snapshotIndex = 0;
    }

    public void setSnapshotIndex(long snapshotIndex) {
        this.snapshotIndex = snapshotIndex;
    }

    @Override
    protected List<WALSegment> getSegmentsToBeDeleted() {
        return getSegmentsBefore(snapshotIndex);
    }

    List<WALSegment> getSegmentsBefore(Long snapshotIndex) {
        List<WALSegment> markedForDeletion = new ArrayList<>();
        List<WALSegment> sortedSavedSegments = wal.getSortedSavedSegments();
        for (WALSegment sortedSavedSegment : sortedSavedSegments) {
            if (sortedSavedSegment.getLastLogEntryIndex() < snapshotIndex) {
                markedForDeletion.add(sortedSavedSegment);
            }
        }
        return markedForDeletion;
    }
}