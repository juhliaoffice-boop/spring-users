package org.example.users.service;

import org.example.users.model.User;
import org.example.users.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)

class UserServiceTest {
    @InjectMocks
    private UserService userService;

    @Mock
    private UserRepository userRepository;

    @Test
    void getUsers() {
    }

    @Test
    void CreateUserShouldSaveValidUser() {
        LocalDate doB = LocalDate.now().minusYears(20);
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password!12345");
        user.setEmail("email1@mailmail.com");
        user.setDoB(doB);
        user.setCreditCard("1234567890123456");
        when(userRepository.existsByUsername("username1")).thenReturn(false);
        when(userRepository.save(any())).thenReturn(user);
        User saved = userService.createUser(user);

        assertEquals("username1", saved.getUsername());
        assertEquals("Password!12345", saved.getPassword());
        assertEquals("email1@mailmail.com", saved.getEmail());
        assertEquals(doB, saved.getDoB());
        assertEquals("1234567890123456", saved.getCreditCard());
        assertNotNull(saved);

        verify(userRepository).save(user);
    }

    @Test
    void CreateUserInvalidDoBShouldFail() {
        User user = new User();
        LocalDate doB = LocalDate.now().minusYears(10);

        user.setDoB(doB);
        assertThrows(HttpClientErrorException.class, () -> {
            userService.validateDoB(doB);
            verify(userRepository, never()).save(any());
        });
    }

    @Test
    void CreateUserShouldFailIfDuplicateUsername() {
        when(userRepository.existsByUsername("username")).thenReturn(true);
        assertThrows(HttpClientErrorException.class, () -> {
            userService.validateDuplicateUsername("username");
        });

    }

    @Test
    void getUsersWithCreditCardTrueShouldReturnUsersWithCard() {
        User userWithCard = new User();
        userWithCard.setCreditCard("1234567890123456");
        when(userRepository.findAll()).thenReturn(List.of(userWithCard));

        List<User> result = userService.getUsers(true);

        assertEquals(1, result.size());
    }

    @Test
    void getUsersWithCreditCardFalseShouldReturnUsersWithoutCard() {
        User userWithoutCard = new User();
        userWithoutCard.setCreditCard("");
        when(userRepository.findAll()).thenReturn(List.of(userWithoutCard));

        List<User> result = userService.getUsers(false);

        assertEquals(1, result.size());
    }
}