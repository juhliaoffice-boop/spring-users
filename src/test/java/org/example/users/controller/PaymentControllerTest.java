package org.example.users.controller;

import org.example.users.model.Payment;
import org.example.users.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PaymentController.class)
public class PaymentControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PaymentService paymentService;

    @Test
    public void getPaymentsShouldReturnList() throws Exception {
        when(paymentService.getPayments()).thenReturn(List.of(new Payment()));
        mockMvc.perform(get("/payments")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());//root is a json array
    }

    @Test
    void createPaymentShouldReturnStatusCreated() throws Exception {
        Payment payment = new Payment();
        when(paymentService.createPayment(payment)).thenReturn(new Payment());

        mockMvc.perform(post("/payments").contentType(MediaType.APPLICATION_JSON)
//   valid json:     {"creditCard": "9012345612345678", "amount": "123"}
                .content("{\"creditCard\": \"9012345612345678\", \"amount\": \"123\"}")).andExpect(status().isCreated());
    }

    @Test
    void createPaymentInvalidCreditCardShouldReturnBadRequest() throws Exception {
        Payment payment = new Payment();
        when(paymentService.createPayment(payment)).thenReturn(new Payment());

        mockMvc.perform(post("/payments").contentType(MediaType.APPLICATION_JSON)
//   invalid   json:  {"creditCard": "123", "amount": "123"}
                .content("{\"creditCard\": \"123\", \"amount\": \"123\"}")).andExpect(status().isBadRequest());
    }

    @Test
    void createInvalidAmountShouldReturnBadRequest() throws Exception {
        Payment payment = new Payment();
        when(paymentService.createPayment(payment)).thenReturn(new Payment());

        mockMvc.perform(post("/payments").contentType(MediaType.APPLICATION_JSON)
//   invalid   json:  {"creditCard": "1234567890123456", "amount": "abc"}
                .content("{\"creditCard\": \"1234567890123456\", \"amount\": \"abc\"}")).andExpect(status().isBadRequest());
    }

}
