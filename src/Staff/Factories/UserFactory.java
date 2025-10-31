package Staff.Factories;

import Staff.Users.User;
import Staff.Users.UserType;

public abstract class UserFactory {
    public abstract User createUser(Long id, String name, UserType userType);
}
