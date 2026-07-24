package com.clothing_store.auth_service.mapper;

import com.clothing_store.auth_service.dto.AuthResponse;
import com.clothing_store.auth_service.dto.RegisterRequest;
import com.clothing_store.auth_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    User toEntity(RegisterRequest registerRequest);

    @Mapping(target = "accessToken", ignore = true)
    @Mapping(target = "tokenType", constant = "Bearer")
    AuthResponse toResponse(User user);
}
