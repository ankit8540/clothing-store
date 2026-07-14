package com.clothingstore.user_service.dto;

import com.clothingstore.user_service.enums.AddressType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequest {

    private String recipientName;

    private String recipientPhone;

    private String houseNo;

    private String street;

    private String landmark;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private boolean defaultAddress;

    private AddressType addressType;
}
