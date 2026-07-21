package com.clothingstore.user_service.mapper;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    Address toEntity(AddressRequest addressRequest);

    AddressResponse toResponse(Address address);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateAddressFromRequest(AddressRequest addressRequest, @MappingTarget Address address);
}
