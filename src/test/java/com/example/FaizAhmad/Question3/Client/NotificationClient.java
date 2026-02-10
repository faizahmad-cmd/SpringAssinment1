package com.example.FaizAhmad.Question3.Client;

import com.example.FaizAhmad.Question3.Client.Service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationClient {



        private MessageService messageService;

        @Autowired
        public NotificationClient(MessageService messageService) {
            this.messageService = messageService;
        }

        public void notifyUser() {
            messageService.sendMessage();
        }

}
