package com.clothing_store.auth_service.service;

import com.clothing_store.auth_service.entity.User;


public interface JwtService {
    String generateToken(User user);

    String extractUserName(String token);

    boolean isValidToken(String token, User user);
}
