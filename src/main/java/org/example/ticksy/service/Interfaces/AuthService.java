package org.example.ticksy.service.Interfaces;

import org.example.ticksy.dto.request.LoginRequest;
import org.example.ticksy.dto.request.RegisterRequest;
import org.example.ticksy.dto.response.AuthResponse;
import org.example.ticksy.dto.response.UserResponse;
import org.example.ticksy.entity.User;

public interface AuthService {
    AuthResponse login(LoginRequest request);
    UserResponse register(RegisterRequest request);
    UserResponse getCurrentUser(User user);
}
