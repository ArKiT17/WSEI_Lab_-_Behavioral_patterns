package Rooms;

public enum RoomStatus {
    OCCUPIED("Occupied"),
    FREE("Free");

    private final String name;

    RoomStatus(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
