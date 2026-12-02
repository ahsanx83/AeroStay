package com.example.hotelbooking.application.port.in;

import com.example.hotelbooking.application.dto.AuthResponse;
import com.example.hotelbooking.application.dto.LoginRequest;
import com.example.hotelbooking.application.dto.RegisterRequest;

public interface AuthUseCase {
    AuthResponse register(RegisterRequest req);
    AuthResponse login(LoginRequest req, String requiredRole);
    AuthResponse refresh(String refreshToken);
    void logout(String refreshToken);
}
