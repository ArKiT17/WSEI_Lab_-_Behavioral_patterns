package Staff.Users;

public class LecturerUser extends User {
    public LecturerUser(Long id, String name, UserType userType) {
        super(id, name, userType);
    }

    @Override
    public void showPermissions() {
        System.out.println("Access to lecture rooms and classrooms.");
    }
}
