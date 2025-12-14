package org.example.dao.impl;

import org.example.dao.UserDao;
import org.example.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryUserDao implements UserDao {
    private final Map<Long, User> storage = new HashMap<>();
    private long seq = 1L;


    @Override
    public User save(User user) {
        User toSave = user;
        if (user.getId() == 0L) {
            toSave = new User(seq++, user.getUsername(), user.getPassword(), user.getRole());
        }
        storage.put(toSave.getId(), toSave);
        return toSave;
    }

    @Override
    public Optional<User> findById(long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return storage.values()
                .stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }
}
