package org.example.users.service;

import org.example.users.model.Payment;
import org.example.users.repository.PaymentRepository;
import org.example.users.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void getPaymentsShouldReturnAllPayments() {
        when(paymentRepository.findAll()).thenReturn(List.of(new Payment()));
        List<Payment> payments = paymentService.getPayments();

        assertNotNull(payments);
        assertFalse(payments.isEmpty());
    }

    @Test
    void createPaymentShouldSaveAndReturnPayment() {
        Payment payment = new Payment();
        payment.setCreditCard("1234567890123456");
        when(userRepository.existsByCreditCard("1234567890123456")).thenReturn(true);
        when(paymentRepository.save(any(Payment.class))).thenReturn(payment);

        Payment result = paymentService.createPayment(payment);
        assertNotNull(result);
        verify(paymentRepository).save(payment);
    }

    @Test
    void createPaymentUnregisteredCreditCardShouldFail() {
        Payment payment = new Payment();
        payment.setCreditCard("1111111111111111");
        when(userRepository.existsByCreditCard("1111111111111111")).thenReturn(false);
        assertThrows(HttpClientErrorException.class, () -> paymentService.createPayment(payment));
    }

}