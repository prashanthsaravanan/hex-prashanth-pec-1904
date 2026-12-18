package oops.login.repository;

import oops.login.entity.Users;
import oops.login.enums.Role;

public class UserRepository {
    public Users[] getAllUsers(){
        Users u1 = new Users(1,"harry", "harry@123", Role.LEARNER, true);
        Users u2 = new Users(2,"ronald", "ronald@123", Role.LEARNER, false);
        Users u3 = new Users(3,"albus", "albus@123", Role.INSTRUCTOR, true);
        Users[] usersArry = new Users[]{u1,u2,u3};
        return usersArry;
    }
}
