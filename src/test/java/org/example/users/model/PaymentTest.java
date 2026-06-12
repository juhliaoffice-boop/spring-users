package org.example.users.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;

@ExtendWith(MockitoExtension.class)
public class PaymentTest {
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
    void whenValidPaymentShouldValidate() {
        Payment payment = new Payment();
        payment.setCreditCard("1234567890123456");
        payment.setAmount(123);
        Set<ConstraintViolation<Payment>> violations = validator.validate(payment);
        assertThat(violations).isEmpty();
    }

    @Test
    public void whenCreditCardIsInvalidThenShouldFail() {
        Payment payment = new Payment();
        payment.setCreditCard("1234-5678-9012-3456");
        payment.setAmount(224);

        Set<ConstraintViolation<Payment>> violations = validator.validate(payment);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Credit card number must contain 16 digits only");
    }

    @Test
    public void whenCreditCardIsInvalidLengthThenShouldFail() {
        Payment payment = new Payment();
        payment.setAmount(147);
        payment.setCreditCard("1234");

        Set<ConstraintViolation<Payment>> violations = validator.validate(payment);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Credit card number must contain 16 digits only");
    }

    @Test
    public void whenAmountIsInvalidThenShouldFail() {
        Payment payment = new Payment();
        payment.setCreditCard("1234567890123456");
        payment.setAmount(12142);

        Set<ConstraintViolation<Payment>> violations = validator.validate(payment);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Amount must contain 3 digits only");
    }

    @Test
    public void whenAmountCardIsInvalidLengthThenShouldFail() {
        Payment payment = new Payment();
        payment.setAmount(12);
        payment.setCreditCard("1234567890123456");

        Set<ConstraintViolation<Payment>> violations = validator.validate(payment);
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getMessage()).isEqualTo("Amount must contain 3 digits only");
    }

    @Test
    void getIdShouldReturnSetId() {
        Payment payment = new Payment();
        Long expectedId = 1L;

        payment.setId(expectedId);
        Long actualId = payment.getId();

        assertEquals(expectedId, actualId);
    }

    @Test
    void getCreditCardShouldReturnSetCreditCard() {
        Payment payment = new Payment();
        String expectedCreditCard = "1234567890123456";

        payment.setCreditCard(expectedCreditCard);
        String actualCreditCard = payment.getCreditCard();

        assertEquals(expectedCreditCard, actualCreditCard);
    }

    @Test
    void getAmountShouldReturnSetAmount() {
        Payment payment = new Payment();
        int expectedAmount = 100;

        payment.setAmount(expectedAmount);
        int actualAmount = payment.getAmount();

        assertEquals(expectedAmount, actualAmount,  0.001);
    }

}
