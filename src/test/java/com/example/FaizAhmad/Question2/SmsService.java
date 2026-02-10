package com.example.FaizAhmad.Question2;

import org.springframework.stereotype.Component;


@Component
public class SmsService  implements MessageService{


    @Override
    public void sendMessage(String message) {
        System.out.println("SMS sent: " + message);
    }
}

