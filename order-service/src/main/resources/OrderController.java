package com.example.order;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping
    public List<Map<String, Object>> getOrders() {
        return List.of(Map.of("orderId", "ORD-1001", "status", "CONFIRMED", "total", 1225.50));
    }

    @PostMapping("/checkout")
    public Map<String, Object> checkout(@RequestBody Map<String, Object> orderRequest) {
        return Map.of("orderId", "ORD-1002", "status", "SUCCESS", "details", orderRequest);
    }
}