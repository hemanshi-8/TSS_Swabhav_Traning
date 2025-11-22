package com.tss.service.impl;

import org.springframework.stereotype.Component;
import com.tss.service.PaymentService;

@Component("upi")
public class UpiPaymentService implements PaymentService {

    @Override
    public String processPayment() {
        return "Processing payment via UPI";
    }
}
