package com.cafe.service;

import com.cafe.dto.LoginRequest;
import com.cafe.dto.RegisterRequest;
import com.cafe.entites.User;

public interface AuthService {

    User register(RegisterRequest req);

    User login(LoginRequest req);
}
