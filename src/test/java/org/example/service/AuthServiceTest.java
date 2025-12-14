package org.example.service;

import org.example.dao.impl.InMemoryUserDao;
import org.example.model.Role;
import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(new InMemoryUserDao());
    }

    @Test
    void register_createsUserWithGivenData() {
        User user = authService.register("alice", "pwd", Role.USER);

        assertNotNull(user);
        assertTrue(user.getId() > 0);
        assertEquals("alice", user.getUsername());
        assertEquals("pwd", user.getPassword());
        assertEquals(Role.USER, user.getRole());
    }

    @Test
    void login_successfulWithCorrectCredentials() {
        authService.register("bob", "secret", Role.USER);

        boolean result = authService.login("bob", "secret");

        assertTrue(result);
        assertNotNull(authService.getCurrentUser());
        assertEquals("bob", authService.getCurrentUser().getUsername());
    }

    @Test
    void login_failsWithWrongPassword() {
        authService.register("bob", "secret", Role.USER);

        boolean result = authService.login("bob", "wrong");

        assertFalse(result);
        assertNull(authService.getCurrentUser());
    }

    @Test
    void logout_clearsCurrentUser() {
        authService.register("bob", "secret", Role.USER);
        authService.login("bob", "secret");

        authService.logout();

        assertNull(authService.getCurrentUser());
    }
}
