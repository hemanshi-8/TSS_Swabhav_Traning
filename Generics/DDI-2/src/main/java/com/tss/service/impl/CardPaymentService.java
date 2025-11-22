package com.tss.service.impl;

import org.springframework.stereotype.Component;
import com.tss.service.PaymentService;

@Component("card")
public class CardPaymentService implements PaymentService {

    @Override
    public String processPayment() {
        return "Processing payment via Card";
    }
}
