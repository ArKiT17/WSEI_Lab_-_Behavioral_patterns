package Staff.Users;

public class StudentUser extends User {
    public StudentUser(Long id, String name, UserType userType) {
        super(id, name, userType);
    }

    @Override
    public void showPermissions() {
        System.out.println("Access to classrooms during scheduled classes.");
    }
}
