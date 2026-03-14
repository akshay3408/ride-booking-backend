package com.example.akshay.controller;

import com.example.akshay.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public String createPayment(@RequestParam double amount) throws Exception {

        return paymentService.createPayment(amount);

    }
} 
