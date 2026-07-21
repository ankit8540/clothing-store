package com.clothingstore.user_service.service;

import com.clothingstore.user_service.dto.UserRequest;
import com.clothingstore.user_service.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest userRequest);

    UserResponse getUsersById(Long id);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long userId, UserRequest userRequest);

    void deleteUser(Long userId);

}
