package distributedpatterns.wal;

public class SnapShot {
    private final byte[] serializedState;
    private final Long lastAppliedLogIndex;

    public SnapShot(byte[] serializedState, Long lastAppliedLogIndex) {
        this.serializedState = serializedState;
        this.lastAppliedLogIndex = lastAppliedLogIndex;
    }

    public byte[] getSerializedState() {
        return serializedState;
    }

    public Long getLastAppliedLogIndex() {
        return lastAppliedLogIndex;
    }
}