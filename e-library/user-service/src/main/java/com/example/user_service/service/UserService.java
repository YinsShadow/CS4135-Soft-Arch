package com.example.user_service.service;

import com.example.user_service.model.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final String FILE_PATH = "users.json";
    private final ObjectMapper mapper = new ObjectMapper();

    // Read all users
    public List<User> getUsers() throws IOException {
        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        return mapper.readValue(file, new TypeReference<List<User>>() {});
    }

    // Save users (NEW helper)
    public void saveUsers(List<User> users) throws IOException {
        mapper.writeValue(new File(FILE_PATH), users);
    }

    // Find user for login
    public User login(String email, String password) throws IOException {
        List<User> users = getUsers();

        for (User user : users) {
            if (user.getEmail().equals(email) &&
                user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }

    // Add new user
    public void addUser(User newUser) throws IOException {
        List<User> users = getUsers();

        users.add(newUser);

        saveUsers(users);
    }

    // ✅ DELETE USER
    public void deleteUser(String userId) throws IOException {
        List<User> users = getUsers();

        users.removeIf(user -> user.getUserId().equals(userId));

        saveUsers(users);
    }

    public void toggleUserRole(String userId) throws IOException {
    List<User> users = getUsers();

    for (User user : users) {
        if (user.getUserId().equals(userId)) {
            if ("ADMIN".equals(user.getRole())) {
                user.setRole("USER");
            } else {
                user.setRole("ADMIN");
            }
        }
    }

    saveUsers(users);
}

    // ✅ BAN USER (simple version)
    // public void banUser(String userId) throws IOException {
    //     List<User> users = getUsers();

    //     for (User user : users) {
    //         if (user.getUserId().equals(userId)) {
    //             // simple approach: change role to BANNED
    //             user.setRole("BANNED");
    //         }
    //     }

    //     saveUsers(users);
    // }
}