package com.clothingstore.user_service.service;

import com.clothingstore.user_service.dto.UserRequest;
import com.clothingstore.user_service.dto.UserResponse;

public interface UserService {
    UserResponse createUser(UserRequest userRequest);

    UserResponse getUsersById(Long id);

}
