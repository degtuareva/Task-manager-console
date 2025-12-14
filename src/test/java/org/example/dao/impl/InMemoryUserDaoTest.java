package org.example.dao.impl;

import org.example.model.Role;
import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryUserDaoTest {

    private InMemoryUserDao userDao;

    @BeforeEach
    void setUp() {
        userDao = new InMemoryUserDao();
    }

    @Test
    void save_assignsSequentialIds() {
        User u1 = userDao.save(new User(0L, "u1", "p1", Role.USER));
        User u2 = userDao.save(new User(0L, "u2", "p2", Role.ADMIN));

        assertEquals(1L, u1.getId());
        assertEquals(2L, u2.getId());
    }

    @Test
    void findById_returnsSavedUser() {
        User u1 = userDao.save(new User(0L, "u1", "p1", Role.USER));

        Optional<User> found = userDao.findById(u1.getId());

        assertTrue(found.isPresent());
        assertEquals("u1", found.get().getUsername());
    }

    @Test
    void findByUsername_returnsExpectedUser() {
        userDao.save(new User(0L, "u1", "p1", Role.USER));
        userDao.save(new User(0L, "u2", "p2", Role.ADMIN));

        Optional<User> found = userDao.findByUsername("u2");

        assertTrue(found.isPresent());
        assertEquals(Role.ADMIN, found.get().getRole());
    }

    @Test
    void findAll_returnsAllUsers() {
        userDao.save(new User(0L, "u1", "p1", Role.USER));
        userDao.save(new User(0L, "u2", "p2", Role.ADMIN));

        List<User> all = userDao.findAll();

        assertEquals(2, all.size());
    }
}
