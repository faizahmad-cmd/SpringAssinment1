package com.example.FaizAhmad.Question3.Client.Service;

import org.springframework.stereotype.Component;

@Component
public class EmailService implements MessageService {
    @Override
    public void sendMessage() {
        System.out.println("Email message sent!");
    }
}
