package com.dao;

import com.enums.Role;
import com.exception.InvalidCredentialException;
import com.model.Learner;

public interface AuthDao  {
    Role login(String username, String password) throws InvalidCredentialException;
    void signup(Learner learner);
    int getLearnerId(String username);
}
