package com.clothingstore.user_service.controller;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping
    public AddressResponse addAddress(@PathVariable Long userId, @RequestBody AddressRequest addressRequest) {
       return addressService.addAddress(userId, addressRequest);
    }


}
