package Notification;

import Rooms.RoomStatus;

public class DashboardObserver implements Observer {
    private final Long id;

    public DashboardObserver(Long id) {
        this.id = id;
    }

    @Override
    public void update(Long roomId, RoomStatus roomStatus) {
        System.out.println("Dashboard " + id + " shows: Room " + roomId + " is " + roomStatus);
    }
}
