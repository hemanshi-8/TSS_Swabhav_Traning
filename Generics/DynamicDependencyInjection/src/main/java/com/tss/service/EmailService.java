package com.tss.service;

import org.springframework.stereotype.Component;

@Component
public class EmailService {

    public String sendEmail() {
        return "Email Sent Successfully!";
    }
}
