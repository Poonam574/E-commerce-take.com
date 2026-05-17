package com.payment_service.controller;

import com.payment_service.dto.PaymentLinkRequest;
import com.payment_service.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(
            PaymentService paymentService
    ) {
        this.paymentService = paymentService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(
            @RequestBody PaymentLinkRequest request
    ) throws Exception {

        String paymentUrl =
                paymentService.createCheckoutSession(request);

        return ResponseEntity.ok(paymentUrl);
    }
    @GetMapping("/success")
    public String success() {
        return "Payment Success";
    }

    @GetMapping("/cancel")
    public String cancel() {
        return "Payment Cancelled";
    }
}