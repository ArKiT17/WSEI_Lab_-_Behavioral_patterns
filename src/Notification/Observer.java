package Notification;

import Rooms.RoomStatus;

public interface Observer {
    void update(Long roomId, RoomStatus roomStatus);
}
