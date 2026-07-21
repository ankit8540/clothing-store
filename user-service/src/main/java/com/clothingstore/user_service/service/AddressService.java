package com.clothingstore.user_service.service;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;

import java.util.List;

public interface AddressService {

    AddressResponse addAddress(Long userId, AddressRequest request);

    List<AddressResponse> getAllAddresses(Long userId);

    public AddressResponse updateAddress(Long userId,  Long addressId, AddressRequest request);

    void  deleteAddress(Long userId, Long addressId);
}
