package com.clothingstore.user_service.utility;

import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    public AddressResponse toResponse(Address address) {
        return AddressResponse.builder()
                .id(address.getId())
                .recipientName(address.getFullName())
                .recipientPhone(address.getMobileNumber())
                .houseNo(address.getHouseNo())
                .street(address.getStreet())
                .landmark(address.getLandmark())
                .city(address.getCity())
                .state(address.getState())
                .country(address.getCountry())
                .postalCode(address.getZipCode())
                .addressType(address.getAddressType())
                .defaultAddress(address.isDefaultAddress())
                .build();
    }
}
