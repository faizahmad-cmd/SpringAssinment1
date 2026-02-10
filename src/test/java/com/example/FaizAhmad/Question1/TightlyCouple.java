package com.example.FaizAhmad.Question1;

public class TightlyCouple {
    public void process() {
        // Directly creating dependency → Tightly Coupled
        EmailService emailService = new EmailService();
        emailService.sendEmail("Hello from Tightly Coupled App!");
    }
}
