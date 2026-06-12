package org.example.users.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UserTest {
    @Autowired
    private ValidatorFactory validatorFactory;

    @Autowired
    private Validator validator;

    @BeforeEach
    public void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @Test
    public void whenUserNameIsNullThenShouldFail() {
        User user = new User();
        user.setUsername(null);
        user.setPassword("Password@123456");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Username is required");
    }

    @Test
    public void whenPasswordIsNullThenShouldFail() {
        User user = new User();
        user.setUsername("username2");
        user.setPassword(null);
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Password is required");
    }

    @Test
    public void whenEmailIsNullThenShouldFail() {
        User user = new User();
        user.setUsername("username2");
        user.setPassword("Password@1234");
        user.setEmail(null);
        user.setDoB(LocalDate.of(1980, 1, 1));

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Email is required");
    }

    @Test
    public void whenDoBIsNullThenShouldFail() {
        User user = new User();
        user.setUsername("username2");
        user.setPassword("Password@1234");
        user.setEmail("email@gmails.com");
        user.setDoB(null);

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Date of birth is required");
    }

    @Test
    public void whenPasswordIsInvalidThenShouldFail() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("password");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Password minimum length 8, must contain at least one uppercase letter and one number");
    }

    @Test
    public void whenEmailIsInvalidThenShouldFail() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password&1234");
        user.setEmail("email.gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Email format is invalid");
    }

    @Test
    public void whenCreditCardIsInvalidThenShouldFail() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password&1234");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));
        user.setCreditCard("1234-5678-9012-3456");

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Credit card number must contain 16 digits only");
    }

    @Test
    public void whenCreditCardIsInvalidLengthThenShouldFail() {
        User user = new User();
        user.setUsername("username1");
        user.setPassword("Password&1234");
        user.setEmail("email@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));
        user.setCreditCard("1234");

        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Credit card number must contain 16 digits only");
    }

    @Test
    void whenValidUserThenShouldValidate() {
        User user = new User();
        user.setUsername("username2");
        user.setPassword("Password@1234");
        user.setEmail("username2@gmails.com");
        user.setDoB(LocalDate.of(1980, 1, 1));
        user.setCreditCard("1234567890123456");
        Set<ConstraintViolation<User>> violations = validator.validate(user);
        assertThat(violations).isEmpty();
    }

    @Test
    void getIdShouldReturnSetId() {
        User user = new User();
        Long expectedId = 1L;

        user.setId(expectedId);
        Long actualId = user.getId();

        assertEquals(expectedId, actualId);
    }

    @Test
    void getUsernameShouldReturnSetUsername() {
        User user = new User();
        String expectedUsername = "username1";

        user.setUsername(expectedUsername);
        String actualUsername = user.getUsername();

        assertEquals(expectedUsername, actualUsername);
    }

    @Test
    void getPasswordShouldReturnSetPassword() {
        User user = new User();
        String expectedPassword = "Password!1234";

        user.setPassword(expectedPassword);
        String actualPassword = user.getPassword();

        assertEquals(expectedPassword, actualPassword);
    }

    @Test
    void getEmailShouldReturnSetEmail() {
        User user = new User();
        String expectedEmail = "username1@gmails.com";

        user.setEmail(expectedEmail);
        String actualEmail = user.getEmail();

        assertEquals(expectedEmail, actualEmail);
    }

    @Test
    void getDoBShouldReturnSetDoB() {
        User user = new User();
        LocalDate expectedDoB = (LocalDate.of(1980, 1, 1));

        user.setDoB(expectedDoB);
        LocalDate actualDoB = user.getDoB();

        assertEquals(expectedDoB, actualDoB);
    }

    @Test
    void getCreditCardShouldReturnSetCreditCard() {
        User user = new User();
        String expectedCreditCard = "9874563210987456";

        user.setCreditCard(expectedCreditCard);
        String actualCreditCard = user.getCreditCard();

        assertEquals(expectedCreditCard, actualCreditCard);
    }

    @AfterEach
    void tearDown() {
    }

}
