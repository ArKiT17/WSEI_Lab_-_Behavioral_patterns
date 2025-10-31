package Staff.Factories;

import Staff.Users.StudentUser;
import Staff.Users.User;
import Staff.Users.UserType;

public class StudentFactory extends UserFactory {
    @Override
    public User createUser(Long id, String name, UserType userType) {
        return new StudentUser(id, name, userType);
    }
}
