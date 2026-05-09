package com.primetrade.taskmanagement.service;

import com.primetrade.taskmanagement.dto.JwtResponse;
import com.primetrade.taskmanagement.dto.LoginRequest;
import com.primetrade.taskmanagement.dto.RegisterRequest;

public interface AuthService {
    void registerUser(RegisterRequest registerRequest);
    JwtResponse authenticateUser(LoginRequest loginRequest);
}
