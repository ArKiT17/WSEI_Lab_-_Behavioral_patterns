import Notification.DashboardObserver;
import Notification.MobileAppObserver;
import Notification.Observer;
import Rooms.Room;
import Rooms.RoomStatus;
import Staff.Factories.AdminFactory;
import Staff.Factories.LecturerFactory;
import Staff.Factories.StudentFactory;
import Staff.Factories.UserFactory;
import Staff.Users.User;
import Staff.Users.UserType;

public class Main {
    public static void main(String[] args) {
        // Singleton example
        AccessPolicyManager accessPolicy = AccessPolicyManager.getInstance();
        accessPolicy.showAccessPolicy();

        accessPolicy.setAccessPolicy("Access provides by ID cards");
        accessPolicy.showAccessPolicy();

        // Factory method example
        UserFactory adminFactory = new AdminFactory();
        UserFactory lecturerFactory = new LecturerFactory();
        UserFactory studentFactory = new StudentFactory();

        User admin = adminFactory.createUser(1L, "ad1", UserType.ADMIN);
        User lecturer = lecturerFactory.createUser(1001L, "lec1", UserType.LECTURER);
        User student = studentFactory.createUser(10001L, "stu1", UserType.STUDENT);

        admin.showPermissions();
        lecturer.showPermissions();
        student.showPermissions();

        // Observer example
        Room room = new Room(402L);
        Observer dashboard = new DashboardObserver(1L);
        Observer scheduleApp = new MobileAppObserver("Schedule App");
        Observer chatBot = new MobileAppObserver("School chat bot");

        room.addObserver(dashboard);
        room.addObserver(scheduleApp);
        room.addObserver(chatBot);

        room.setRoomStatus(RoomStatus.OCCUPIED);
        room.setRoomStatus(RoomStatus.FREE);
    }
}