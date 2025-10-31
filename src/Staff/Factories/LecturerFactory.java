package Staff.Factories;

import Staff.Users.LecturerUser;
import Staff.Users.User;
import Staff.Users.UserType;

public class LecturerFactory extends UserFactory {
    @Override
    public User createUser(Long id, String name, UserType userType) {
        return new LecturerUser(id, name, userType);
    }
}
