package com.example.FaizAhmad.Question5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentClient {

    @Autowired
    private PaymentService paymentService;

    public void makePayment() {
        paymentService.pay();
    }
}
