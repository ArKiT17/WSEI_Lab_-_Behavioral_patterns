package Rooms;

import Notification.Observer;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private final List<Observer> observers = new ArrayList<>();
    private final Long id;
    private RoomStatus roomStatus;

    public Room(Long id) {
        this.id = id;
        this.roomStatus = RoomStatus.FREE;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(id, this.roomStatus);
        }
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
        notifyObservers();
    }
}
