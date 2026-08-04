package com.clothing_store.auth_service.service;

import com.clothing_store.auth_service.entity.User;
import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.function.Function;


public interface JwtService {
    String generateAccessToken(User user);

    String generateRefreshToken(User user);

    String extractUserName(String token);

    boolean isValidToken(String token, UserDetails userDetails);

    <T> T extractClaim(String token, Function<Claims, T> claimsResolver);

    boolean isRefreshToken(String token);
}
