package org.example.ticksy.service;

import org.example.ticksy.dto.request.LoginRequest;
import org.example.ticksy.dto.request.RegisterRequest;
import org.example.ticksy.dto.response.AuthResponse;
import org.example.ticksy.dto.response.UserResponse;
import org.example.ticksy.entity.User;
import org.example.ticksy.exception.ApiException;
import org.example.ticksy.repository.DepartmentRepository;
import org.example.ticksy.repository.UserRepository;
import org.example.ticksy.security.JwtService;
import org.example.ticksy.service.Interfaces.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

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
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        String email = request.email().trim().toLowerCase();
        User user = userRepository.findByEmailIgnoreCase(email).orElseThrow(
                () -> new ApiException(HttpStatus.FORBIDDEN,"Invalid email or password")
        );
        if(!user.isActive())throw new ApiException(HttpStatus.FORBIDDEN,"this user is inactive");
        if(!passwordEncoder.matches(request.password(), user.getPassword())){
            throw  new ApiException(HttpStatus.FORBIDDEN,"Invalid email or password");
        }
        String token = jwtService.generateToken(user);
        return AuthResponse.of(token,UserResponse.from(user));
    }

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if(userRepository.existsByEmailIgnoreCase(email)){
            throw new ApiException(HttpStatus.CONFLICT,"User already exist");
        }
        User user = new User();
        user.setEmail(request.email());
        user.setName(request.name());
        user.setRole(request.role());
        user.setPassword(request.);
    }

    @Override
    public UserResponse getCurrentUser(User user) {
        return null;
    }
}
