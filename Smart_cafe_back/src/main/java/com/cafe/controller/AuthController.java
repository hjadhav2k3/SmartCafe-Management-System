package com.cafe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.cafe.dto.LoginRequest;
import com.cafe.dto.RegisterRequest;
import com.cafe.entites.User;
import com.cafe.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")   // your React port
public class AuthController {

    @Autowired
    private AuthService authService;

    // REGISTER API
    @PostMapping("/register")
    public User registerUser(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // LOGIN API
    @PostMapping("/login")
    public User loginUser(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
