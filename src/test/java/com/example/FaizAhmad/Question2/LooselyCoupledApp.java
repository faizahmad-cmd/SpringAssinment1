package com.example.FaizAhmad.Question2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LooselyCoupledApp {
    private final MessageService messageService;

    @Autowired
    public LooselyCoupledApp(MessageService messageService) {
        this.messageService = messageService;
    }

    public void process() {
        messageService.sendMessage("Hello from Loosely Coupled App!");
    }
}
