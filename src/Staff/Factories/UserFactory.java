package Staff.Factories;

import Staff.Users.User;

public abstract class UserFactory {
    public abstract User createUser(Long id, String name);
}
