package com.clothingstore.user_service.controller;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users/{userId}/addresses")
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping
    public ResponseEntity<AddressResponse> addAddress(@PathVariable Long userId, @Valid @RequestBody AddressRequest addressRequest) {
        AddressResponse addressResponse = addressService.addAddress(userId, addressRequest);
        return new ResponseEntity<>(addressResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public List<AddressResponse> getAllAddresses(@PathVariable Long userId) {
        return addressService.getAllAddresses(userId);
    }

    @PutMapping("/{addressId}")
    public AddressResponse updateAddress(@PathVariable Long userId,@Valid @RequestBody AddressRequest addressRequest, @PathVariable Long addressId) {
       return addressService.updateAddress(userId,  addressId, addressRequest);
    }

    @DeleteMapping("{addressId}")
    public void deleteAddress(@PathVariable Long userId, @PathVariable Long addressId) {
        addressService.deleteAddress(userId,  addressId);
    }


}
