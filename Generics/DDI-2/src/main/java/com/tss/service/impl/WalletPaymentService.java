package com.tss.service.impl;

import org.springframework.stereotype.Component;
import com.tss.service.PaymentService;

@Component("wallet")
public class WalletPaymentService implements PaymentService {

    @Override
    public String processPayment() {
        return "Processing payment via Wallet";
    }
}
