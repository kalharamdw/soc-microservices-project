package com.example.product;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping
    public List<Map<String, Object>> getAllProducts() {
        return List.of(
            Map.of("id", "1", "name", "Laptop Pro", "price", 1200.00),
            Map.of("id", "2", "name", "Wireless Mouse", "price", 25.50)
        );
    }

    @GetMapping("/{id}")
    public Map<String, Object> getProductById(@PathVariable String id) {
        return Map.of("id", id, "name", "Product " + id, "price", 99.99);
    }
}