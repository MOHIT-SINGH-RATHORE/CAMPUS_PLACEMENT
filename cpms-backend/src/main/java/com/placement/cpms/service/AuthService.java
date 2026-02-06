package com.placement.cpms.service;

import com.placement.cpms.dto.AuthResponse;
import com.placement.cpms.dto.LoginRequest;
import com.placement.cpms.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
