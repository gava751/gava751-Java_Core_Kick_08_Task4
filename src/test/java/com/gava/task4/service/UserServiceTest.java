package com.gava.task4.service;

import com.gava.task4.dao.UserDao;
import com.gava.task4.model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {
    private UserDao userDao;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userDao = mock(UserDao.class);
        userService = new UserService(userDao);
    }

    @Test
    void testLoginSuccess() {
        User user = new User(1L, "admin", "pass", "ADMIN");
        when(userDao.findByUsername("admin")).thenReturn(Optional.of(user));

        Optional<User> result = userService.login("admin", "pass");
        Assertions.assertAll(() -> assertTrue(result.isPresent()), () -> assertEquals("admin", result.get().getUsername()));
    }

    @Test
    void testLoginWrongPassword() {
        User user = new User(1L, "admin", "pass", "ADMIN");
        when(userDao.findByUsername("admin")).thenReturn(Optional.of(user));

        Optional<User> result = userService.login("admin", "wrong");

        assertFalse(result.isPresent());
    }

    @Test
    void testRegisterUserExists() {
        when(userDao.findByUsername("existing")).thenReturn(Optional.of(new User(1L, "existing", "p", "U")));

        boolean result = userService.register("existing", "password");

        assertFalse(result);
        verify(userDao, never()).save(any());
    }
}