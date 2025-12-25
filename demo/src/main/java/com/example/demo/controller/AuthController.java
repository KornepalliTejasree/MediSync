package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> userData) {
        try {
            User newUser = new User();
            newUser.setName(userData.get("name"));
            newUser.setUsername(userData.get("email")); // Mapping form email to DB username
            newUser.setPassword(userData.get("password"));
            newUser.setRole(userData.get("role"));

            userRepository.save(newUser); // This physically writes to the database
            return ResponseEntity.ok().body(Map.of("message", "Success"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("message", "DB Error: " + e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> creds) {
        // Find user by the email provided in the login username field
        Optional<User> user = userRepository.findByUsername(creds.get("username"));

        if (user.isPresent() && user.get().getPassword().equals(creds.get("password"))) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}