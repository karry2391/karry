package com.myfitness.dao;

import com.myfitness.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserDao {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public boolean register(String username, String password) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, new User(username, password));
        return true;
    }

    public User authenticate(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
