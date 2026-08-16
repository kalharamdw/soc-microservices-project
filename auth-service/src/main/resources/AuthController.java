package com.example.auth;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> user) {
        return Map.of("status", "success", "message", "User registered: " + user.get("username"));
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> credentials) {
        return Map.of("token", "mock-jwt-token-xyz123", "username", credentials.getOrDefault("username", "user"));
    }
}