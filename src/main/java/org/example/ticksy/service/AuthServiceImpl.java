package org.example.ticksy.service;

import org.example.ticksy.dto.request.LoginRequest;
import org.example.ticksy.dto.request.RegisterRequest;
import org.example.ticksy.dto.response.AuthResponse;
import org.example.ticksy.dto.response.UserResponse;
import org.example.ticksy.entity.User;
import org.example.ticksy.service.Interfaces.AuthService;

public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }

    @Override
    public UserResponse register(RegisterRequest request) {
        return null;
    }

    @Override
    public UserResponse getCurrentUser(User user) {
        return null;
    }
}
