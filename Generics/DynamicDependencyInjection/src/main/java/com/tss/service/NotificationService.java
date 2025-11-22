package com.tss.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationService {

    public String notifyUser() {
        return "User Notified!";
    }
}
