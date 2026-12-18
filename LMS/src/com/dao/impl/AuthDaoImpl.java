package com.dao.impl;

import com.dao.AuthDao;
import com.enums.Role;
import com.model.Learner;
import com.repository.AuthRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {

    AuthRepository authRepository = new AuthRepository();
    @Override
    public Role login(String username, String password) {
        Role role = authRepository.login(username,password);
        return role;
    }

    @Override
    public void signup(Learner learner) {
        try {
            authRepository.signUp(learner);
        } catch (SQLException e) {
            IO.println("Problem in signing up, contact admin");
        }
    }

    @Override
    public int getLearnerId(String username) {
        return authRepository.getLearnerId(username);
    }
}
