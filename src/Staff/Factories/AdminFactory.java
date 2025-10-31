package Staff.Factories;

import Staff.Users.AdminUser;
import Staff.Users.User;
import Staff.Users.UserType;

public class AdminFactory extends UserFactory {
    @Override
    public User createUser(Long id, String name, UserType userType) {
        return new AdminUser(id, name, userType);
    }
}
