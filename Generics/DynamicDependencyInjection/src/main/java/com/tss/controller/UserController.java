package com.tss.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.service.EmailService;
import com.tss.service.PaymentService;
import com.tss.service.NotificationService;

@RestController
@RequestMapping("/api")
public class UserController extends BaseController {

    @GetMapping("/pay")
    public String pay() {
        return get(PaymentService.class).processPayment();
    }

    @GetMapping("/email")
    public String email() {
        return get(EmailService.class).sendEmail();
    }

    @GetMapping("/notify")
    public String notifyUser() {
        return get(NotificationService.class).notifyUser();
    }
}
