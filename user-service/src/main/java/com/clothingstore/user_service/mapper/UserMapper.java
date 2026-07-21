package com.clothingstore.user_service.mapper;

import com.clothingstore.user_service.dto.UserRequest;
import com.clothingstore.user_service.dto.UserResponse;
import com.clothingstore.user_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface UserMapper {

    User toEntity(UserRequest userRequest);


    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateUserFromRequest(UserRequest userRequest, @MappingTarget User user);
}
