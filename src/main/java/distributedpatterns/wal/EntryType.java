package distributedpatterns.wal;

public enum EntryType {
    DATA(1),
    COMMIT(2),
    CHECKPOINT(3);

    private final int value;

    EntryType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static EntryType fromValue(int value) {
        for (EntryType type : values()) {
            if (type.value == value) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown EntryType value: " + value);
    }
}