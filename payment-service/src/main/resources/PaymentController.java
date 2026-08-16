package com.example.payment;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @PostMapping("/process")
    public Map<String, Object> processPayment(@RequestBody Map<String, Object> paymentData) {
        return Map.of("transactionId", "TXN-987654", "status", "COMPLETED", "amount", paymentData.get("amount"));
    }

    @GetMapping("/history")
    public List<Map<String, Object>> getPaymentHistory() {
        return List.of(Map.of("transactionId", "TXN-987654", "amount", 1225.50, "date", "2026-08-16"));
    }
}
