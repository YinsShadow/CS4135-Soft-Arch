package com.example.user_service.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/")
    public String home() {
        return "User Service is running!";
    }
    
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) {
        System.out.println("Login request received: " + request.getEmail() + "/" + request.getPassword());

        if ("test@test.com".equals(request.getEmail()) && "1234".equals(request.getPassword())) {
            return Map.of(
                "token", "fake-jwt-token",
                "userId", "1",
                "role", "USER"
            );
        }

        throw new RuntimeException("Invalid credentials");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleJsonParseError(HttpMessageNotReadableException ex) {
        System.out.println("JSON parsing error: " + ex.getMessage());
        return ResponseEntity.badRequest().body("Invalid JSON");
    }
}