package com.example.controller;

import org.springframework.web.bind.annotation.*;

import com.example.util.JwtUtil;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        if ("rushi".equals(username) && "12345".equals(password)) {
            String token = JwtUtil.generateToken(username);
            return "Your JWT Token: " + token;
        } else {
            return "Invalid username or password";
        }
    }

    @GetMapping("/validate")
    public String validate(@RequestParam String token) {
        try {
            String username = JwtUtil.validateToken(token);
            return "Token is valid for user: " + username;
        } catch (Exception e) {
            return "Invalid or expired token!";
        }
    }
}

