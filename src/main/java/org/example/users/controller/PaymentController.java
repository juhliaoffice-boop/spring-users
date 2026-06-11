package org.example.users.controller;

import jakarta.validation.Valid;
import org.example.users.model.Payment;
import org.example.users.model.User;
import org.example.users.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/payments")
    public List<Payment> getPayments(@RequestParam(required = false) Boolean withCreditCard) {
        return paymentService.getPayments();
    }
    @PostMapping("/payments")
    public ResponseEntity<Payment> createPayment(@Valid @RequestBody Payment payment) {
        Payment newPayment = paymentService.createPayment(payment);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPayment);
    }

}
