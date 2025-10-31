package Staff.Users;

public abstract class User {
    protected Long id;
    protected String name;
    protected UserType userType;

    public User(Long id, String name, UserType userType) {
        this.id = id;
        this.name = name;
        this.userType = userType;
    }

    public abstract void showPermissions();
}
