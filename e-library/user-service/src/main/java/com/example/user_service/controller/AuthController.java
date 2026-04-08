package com.example.user_service.controller;

import java.util.Map;
import java.util.List;
import java.io.IOException;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.user_service.service.UserService;
import com.example.user_service.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // ✅ GET USERS (admin only)
    @GetMapping("/users")
    public List<User> getAllUsers(@RequestParam String role) throws IOException {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Access denied");
        }
        return userService.getUsers();
    }

    // ✅ BAN USER
    // @PostMapping("/users/{id}/ban")
    // public ResponseEntity<String> banUser(@PathVariable String id) throws IOException {
    //     userService.banUser(id);
    //     return ResponseEntity.ok("User banned successfully");
    // }

    // ✅ DELETE USER
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id) throws IOException {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @PostMapping("/users/{id}/role")
public ResponseEntity<String> toggleRole(@PathVariable String id) throws IOException {
    userService.toggleUserRole(id);
    return ResponseEntity.ok("User role updated");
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