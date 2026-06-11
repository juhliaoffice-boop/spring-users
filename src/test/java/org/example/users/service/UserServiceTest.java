package org.example.users.service;

import org.example.users.model.User;
import org.example.users.repository.UserRepositoryTest;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.*;


class UserServiceTest {
    @InjectMocks
    UserService userService;

    @Mock
    UserRepositoryTest userRepository;

    @Test
    void getUsers() {
    }

    @Test
    void createUser_shouldSaveValidUser() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password12345");
        user.setEmail("email1@mailmail.com");
        user.setDoB(LocalDate.now().minusYears(20));
        user.setCreditCard("1234567890123456");
//        when(userRepository.save(any())).thenReturn(user);
        User saved = userService.createUser(user);

        assertEquals("username1", saved.getUsername());
        assertEquals("Password12345", saved.getPassword());
        assertEquals("email1@mailmail.com", saved.getEmail());
        assertEquals(LocalDate.now().minusYears(20), saved.getDoB());
        assertEquals("1234567890123456", saved.getCreditCard());

//        verify(userRepository).save(user);

    }

    @Test
    void createUser_validateDoB() {
        User user = new User();
        user.setDoB(LocalDate.now().minusYears(10));
        assertThrows(Exception.class, () -> userService.createUser(user));
//        verify(userRepository, never()).save(any());
    }

    @Test
    void createUser_validateDuplicateUsername() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password12345");
        user.setEmail("email1@mailmail.com");
        user.setDoB(LocalDate.now().minusYears(20));
//        when(userRepository.existsByUsername("username1")).thenReturn(true);
        assertThrows(Exception.class, () -> userService.createUser(user));
//        verify(userRepository, never()).save(any());

    }
}