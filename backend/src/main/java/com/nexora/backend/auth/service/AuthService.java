package com.nexora.backend.auth.service;

import com.nexora.backend.auth.dto.request.RegisterRequest;
import com.nexora.backend.auth.dto.response.AuthResponse;
import com.nexora.backend.auth.dto.request.LoginRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}