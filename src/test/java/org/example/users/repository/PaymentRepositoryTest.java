package org.example.users.repository;

import org.example.users.model.Payment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class PaymentRepositoryTest {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void savePaymentShouldReturnSavedPayment() {
        int amount = 123;
        Payment payment = new Payment();
        payment.setAmount(amount);
payment.setCreditCard("1234567890123456");
        Payment savedPayment = entityManager.persistAndFlush(payment);
        assertThat(savedPayment.getId()).isNotNull();
        assertThat(savedPayment.getAmount()).isEqualTo(amount);
    }

    @Test
    void findAllShouldReturnEmptyList() {
        List<Payment> result = paymentRepository.findAll();
        assertThat(result).isEmpty();
    }
}
