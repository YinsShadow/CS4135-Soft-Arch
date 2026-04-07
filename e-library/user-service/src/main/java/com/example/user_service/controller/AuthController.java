package com.example.user_service.controller;

import java.util.Map;
import java.util.List;                   // For List<User>
import java.io.IOException;              // For reading/writing files
import org.springframework.web.bind.annotation.RequestParam;  // For @RequestParam

import com.example.user_service.service.UserService;
import com.example.user_service.model.User;
import org.springframework.beans.factory.annotation.Autowired;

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

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers(@RequestParam String role) throws IOException {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Access denied");
        }
        return userService.getUsers();
    }

    @GetMapping("/")
    public String home() {
        return "User Service is running!";
    }
    
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest request) throws Exception {

        User user = userService.login(request.getEmail(), request.getPassword());

        if (user != null) {
            return Map.of(
                "token", "fake-jwt-token",
                "userId", user.getUserId(),
                "role", user.getRole()
            );
        }

        throw new RuntimeException("Invalid credentials");
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) throws Exception {
        userService.addUser(user);
        return "User registered!";
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> handleJsonParseError(HttpMessageNotReadableException ex) {
        System.out.println("JSON parsing error: " + ex.getMessage());
        return ResponseEntity.badRequest().body("Invalid JSON");
    }
}