package com.nexora.backend.auth.service.impl;

import com.nexora.backend.auth.dto.request.RegisterRequest;
import com.nexora.backend.auth.dto.response.AuthResponse;
import com.nexora.backend.auth.dto.response.UserResponse;
import com.nexora.backend.auth.entity.AuthProvider;
import com.nexora.backend.auth.entity.Role;
import com.nexora.backend.auth.repository.RoleRepository;
import com.nexora.backend.auth.service.AuthService;
import com.nexora.backend.user.entity.User;
import com.nexora.backend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.nexora.backend.auth.dto.request.LoginRequest;
import com.nexora.backend.security.JwtService;
import com.nexora.backend.auth.exception.InvalidCredentialsException;
import com.nexora.backend.auth.exception.UserAlreadyExistsException;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException(
                    "User already exists with this email"
            );
        }

        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Default role not found"));

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .authProvider(AuthProvider.LOCAL)
                .role(userRole)
                .build();

        User savedUser = userRepository.save(user);

        UserResponse userResponse = UserResponse.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().getName())
                .build();

        return AuthResponse.builder()
                .user(userResponse)
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidCredentialsException(
                                "Invalid email or password"
                        ));

        boolean isPasswordValid = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );

        if (!isPasswordValid) {
            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        String accessToken = jwtService.generateToken(user.getEmail());

        UserResponse userResponse = UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .build();

        return AuthResponse.builder()
                .accessToken(accessToken)
                .user(userResponse)
                .build();
    }
}