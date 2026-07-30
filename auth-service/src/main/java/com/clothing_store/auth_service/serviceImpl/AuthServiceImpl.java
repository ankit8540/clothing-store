package com.clothing_store.auth_service.serviceImpl;

import com.clothing_store.auth_service.dto.AuthResponse;
import com.clothing_store.auth_service.dto.LoginRequest;
import com.clothing_store.auth_service.dto.RegisterRequest;
import com.clothing_store.auth_service.entity.User;
import com.clothing_store.auth_service.enums.Role;
import com.clothing_store.auth_service.exception.EmailAlreadyExistsException;
import com.clothing_store.auth_service.exception.InvalidUserCredentialsException;
import com.clothing_store.auth_service.exception.UserNotFoundException;
import com.clothing_store.auth_service.mapper.AuthMapper;
import com.clothing_store.auth_service.repository.AuthRepository;
import com.clothing_store.auth_service.service.AuthService;
import com.clothing_store.auth_service.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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

        String token = jwtService.generateToken(savedUser);

        AuthResponse response = authMapper.toResponse(savedUser);
        response.setAccessToken(token);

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


        String token = jwtService.generateToken(user);

        AuthResponse response = authMapper.toResponse(user);

        response.setAccessToken(token);

        return response;
    }
}
