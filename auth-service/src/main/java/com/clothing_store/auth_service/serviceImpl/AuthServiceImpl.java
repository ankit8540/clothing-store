package com.clothing_store.auth_service.serviceImpl;

import com.clothing_store.auth_service.dto.*;
import com.clothing_store.auth_service.entity.User;
import com.clothing_store.auth_service.enums.Role;
import com.clothing_store.auth_service.exception.EmailAlreadyExistsException;
import com.clothing_store.auth_service.exception.InvalidTokenException;
import com.clothing_store.auth_service.exception.InvalidUserCredentialsException;
import com.clothing_store.auth_service.exception.UserNotFoundException;
import com.clothing_store.auth_service.mapper.AuthMapper;
import com.clothing_store.auth_service.repository.AuthRepository;
import com.clothing_store.auth_service.security.CustomerUserDetails;
import com.clothing_store.auth_service.security.CustomerUserDetailsService;
import com.clothing_store.auth_service.service.AuthService;
import com.clothing_store.auth_service.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthRepository authRepository;

    private final AuthMapper authMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtService  jwtService;

    private final AuthenticationManager authenticationManager;

    private final CustomerUserDetailsService customerUserDetailsService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if(authRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = authMapper.toEntity(request);

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.CUSTOMER);
        user.setEnabled(true);

        User savedUser = authRepository.save(user);

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(savedUser);

        AuthResponse response = authMapper.toResponse(savedUser);
        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);

        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = authRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidUserCredentialsException("User not found with email: " + request.getEmail()));


        String accessToken = jwtService.generateAccessToken(user);
        String  refreshToken = jwtService.generateRefreshToken(user);

        AuthResponse response = authMapper.toResponse(user);

        response.setAccessToken(accessToken);
        response.setRefreshToken(refreshToken);

        return response;
    }

    @Override
    public UserResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = authRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));

        return authMapper.toUserResponse(user);
    }

    @Override
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String email = jwtService.extractUserName(request.getRefreshToken());

        User user = authRepository.findByEmail(email)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));

        UserDetails userDetails = customerUserDetailsService.loadUserByUsername(user.getEmail());


        if(!jwtService.isValidToken(request.getRefreshToken(), userDetails)){
            throw new InvalidTokenException("Refresh token is invalid or expired");
        }

        String accessToken = jwtService.generateAccessToken(user);

        return authMapper.toResponse(user, accessToken,  request.getRefreshToken());

    }
}
