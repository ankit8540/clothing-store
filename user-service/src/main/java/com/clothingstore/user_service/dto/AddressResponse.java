package com.clothingstore.user_service.dto;

import com.clothingstore.user_service.enums.AddressType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressResponse {

    private Long id;

    private String fullName;

    private String mobileNumber;

    private String houseNo;

    private String street;

    private String landmark;

    private String city;

    private String state;

    private String country;

    private String zipCode;

    private AddressType addressType;

    private boolean defaultAddress;
}
