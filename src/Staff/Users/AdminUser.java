package Staff.Users;

public class AdminUser extends User {
    public AdminUser(Long id, String name, UserType userType) {
        super(id, name, userType);
    }

    @Override
    public void showPermissions() {
        System.out.println("Full access to all areas and system settings.");
    }
}
