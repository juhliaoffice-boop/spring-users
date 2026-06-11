package org.example.users.service;

import org.example.users.model.Payment;
import org.example.users.repository.PaymentRepository;
import org.example.users.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public PaymentService(PaymentRepository paymentRepository, UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    public List<Payment> getPayments() {
        List<Payment> payments = paymentRepository.findAll();
       return payments;
    }

    public Payment createPayment(Payment payment) {
        validateCreditCardRegistered(payment.getCreditCard());
        return paymentRepository.save(payment);
    }
    public void validateCreditCardRegistered(String creditCard) {
        System.out.println("CC " + creditCard + " - " + userRepository.existsByCreditCard(creditCard));
        if (!userRepository.existsByCreditCard(creditCard)) {
            throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "Credit card not registered");//404
        }


    }



}