package com.clothing_store.auth_service.serviceImpl;

import com.clothing_store.auth_service.dto.AuthResponse;
import com.clothing_store.auth_service.dto.LoginRequest;
import com.clothing_store.auth_service.dto.RegisterRequest;
import com.clothing_store.auth_service.entity.User;
import com.clothing_store.auth_service.enums.Role;
import com.clothing_store.auth_service.exception.EmailAlreadyExistsException;
import com.clothing_store.auth_service.exception.UserNotFoundException;
import com.clothing_store.auth_service.mapper.AuthMapper;
import com.clothing_store.auth_service.repository.AuthRepository;
import com.clothing_store.auth_service.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthRepository authRepository;

    private final AuthMapper authMapper;

    private final PasswordEncoder passwordEncoder;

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

        return authMapper.toResponse(savedUser);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = authRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new UserNotFoundException("user not found with email "));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new UserNotFoundException("Invalid email or password");
        }

       return authMapper.toResponse(user);


    }
}
