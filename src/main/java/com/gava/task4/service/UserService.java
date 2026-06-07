package com.gava.task4.service;

import com.gava.task4.dao.UserDao;
import com.gava.task4.model.User;

import java.util.Optional;

public class UserService {
    private final UserDao userDao;

    public UserService() {
        this.userDao = new UserDao();
    }

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public Optional<User> login(String username, String password) {
        Optional<User> user = userDao.findByUsername(username);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            return user;
        }
        return Optional.empty();
    }

    public boolean register(String username, String password) {
        if (userDao.findByUsername(username).isPresent()) {
            return false;
        }
        User newUser = new User(null, username, password, "USER");
        return userDao.save(newUser);
    }
}