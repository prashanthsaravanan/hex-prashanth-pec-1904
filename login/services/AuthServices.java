package oops.login.services;

import oops.login.entity.Users;
import oops.login.repository.UserRepository;

public class AuthServices {

    UserRepository userRepository = new UserRepository();

    public boolean processLogin(String username, String password) {

            // fetch all users from User repository
            Users[] users =  userRepository.getAllUsers();
            for(Users user : users){
                if(user.getUsername().equals(username)  && user.getPassword().equals(password))
                    return true;
            }
            return false;

    }
}
