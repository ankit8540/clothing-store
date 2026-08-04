package com.clothing_store.auth_service.service;

import com.clothing_store.auth_service.dto.*;
import com.clothing_store.auth_service.entity.User;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserResponse getCurrentUser();

    AuthResponse refreshToken(RefreshTokenRequest request);
}
