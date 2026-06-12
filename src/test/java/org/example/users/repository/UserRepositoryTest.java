package org.example.users.repository;

import org.example.users.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void existingUsernameShouldReturnTrue() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password@123456");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));
        entityManager.persistAndFlush(user);

        boolean result = userRepository.existsByUsername("username1");
        assertThat(result).isTrue();
    }

    @Test
    void existingUsernameShouldReturnFalse() {
        boolean result = userRepository.existsByUsername("username2");
        assertThat(result).isFalse();
    }

    @Test
    void existingCreditCardShouldReturnTrue() {
        final String creditCard = "1234567890123456";
        User user = new User();
        user.setCreditCard(creditCard);
        user.setUsername("Username1");
        user.setPassword("Password@123456");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));
        entityManager.persistAndFlush(user);

        boolean result = userRepository.existsByCreditCard(creditCard);
        assertThat(result).isTrue();
    }

    @Test
    void existingCreditCardShouldReturnFalse() {
        boolean result = userRepository.existsByCreditCard("9874563210987456");
        assertThat(result).isFalse();
    }


}
