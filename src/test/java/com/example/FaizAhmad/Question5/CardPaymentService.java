package com.example.FaizAhmad.Question5;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class CardPaymentService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Payment done using Card");
    }
}
