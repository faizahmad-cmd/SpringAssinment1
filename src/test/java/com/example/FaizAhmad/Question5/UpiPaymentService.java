package com.example.FaizAhmad.Question5;

import org.springframework.stereotype.Component;

@Component
public class UpiPaymentService implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Payment done using UPI");
    }
}
