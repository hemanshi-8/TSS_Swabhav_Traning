package com.tss.service.impl;

import org.springframework.stereotype.Component;
import com.tss.service.PaymentService;

@Component
public class PaymentServiceImpl implements PaymentService {

    @Override
    public String processPayment() {
        return "Payment Successful!";
    }
}
