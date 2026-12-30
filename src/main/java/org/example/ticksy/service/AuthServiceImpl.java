package org.example.ticksy.service;

import org.example.ticksy.dto.request.LoginRequest;
import org.example.ticksy.dto.request.RegisterRequest;
import org.example.ticksy.dto.response.AuthResponse;
import org.example.ticksy.dto.response.UserResponse;
import org.example.ticksy.entity.User;
import org.example.ticksy.repository.DepartmentRepository;
import org.example.ticksy.repository.UserRepository;
import org.example.ticksy.security.JwtService;
import org.example.ticksy.service.Interfaces.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository, DepartmentRepository departmentRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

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
