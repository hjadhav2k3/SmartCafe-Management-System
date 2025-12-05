package com.cafe.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cafe.dto.LoginRequest;
import com.cafe.dto.RegisterRequest;
import com.cafe.entites.User;
import com.cafe.repository.UserRepository;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User register(RegisterRequest req) {

        // Check if username already exists
        if (userRepository.findByUsername(req.getUsername()) != null) {
            throw new RuntimeException("Username already taken!");
        }

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPhone(req.getPhone());
        user.setPassword(req.getPassword());  // (⚠ no hashing since you didn't ask)
        user.setRole("USER");

        return userRepository.save(user);
    }

    @Override
    public User login(LoginRequest req) {

        User user = userRepository.findByUsername(req.getUsername());

        if (user == null)
            throw new RuntimeException("User not found!");

        if (!user.getPassword().equals(req.getPassword()))
            throw new RuntimeException("Invalid password!");

        return user;
    }
}
