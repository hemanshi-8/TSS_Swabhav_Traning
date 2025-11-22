package com.tss.controller;

import com.tss.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController extends BaseController {

    @GetMapping("/{mode}")
    public String pay(@PathVariable String mode) {

        PaymentService service = resolve(PaymentService.class, mode);

        return service.processPayment();
    }

    @GetMapping("/modes")
    public Object modes() {
        return com.tss.config.ServiceResolver.getAll(PaymentService.class).keySet();
    }
}
