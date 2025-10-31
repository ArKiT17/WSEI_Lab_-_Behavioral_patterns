package Notification;

import Rooms.RoomStatus;

public class MobileAppObserver implements Observer {
    private final String name;

    public MobileAppObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(Long roomId, RoomStatus roomStatus) {
        System.out.println(name + " shows: Room " + roomId + " is " + roomStatus);
    }
}
