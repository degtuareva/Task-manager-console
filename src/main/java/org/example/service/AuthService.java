package org.example.service;

import org.example.dao.UserDao;
import org.example.model.Role;
import org.example.model.User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserDao userDao;
    private User currentUser;

    public AuthService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User register(String username, String password, Role role) {
        User user = new User(0L, username, password, role);
        return userDao.save(user);
    }

    public boolean login(String username, String password) {
        Optional<User> userOrt = userDao.findByUsername(username);
        if (userOrt.isPresent() && userOrt.get().getPassword().equals(password)) {
            currentUser = userOrt.get();
            return true;
        }
        currentUser = null;
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
