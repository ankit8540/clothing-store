package com.clothingstore.user_service.serviceImpl;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.entity.Address;
import com.clothingstore.user_service.entity.User;
import com.clothingstore.user_service.exception.AddressNotFoundException;
import com.clothingstore.user_service.exception.UserNotFoundException;
import com.clothingstore.user_service.mapper.AddressMapper;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.repository.UserRepository;
import com.clothingstore.user_service.service.AddressService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public AddressResponse addAddress(Long userId, AddressRequest request) {
        User user = findUserById(userId);

        // If this is the first address, make it default

        boolean isFirstAddress = addressRepository.findByUserId(userId).isEmpty();


        if(request.isDefaultAddress()){
            removeCurrentDefaultAddress(userId);
        }

        Address address = addressMapper.toEntity(request);
        address.setUser(user);
        address.setDefaultAddress(isFirstAddress || request.isDefaultAddress());

        Address savedAddress = addressRepository.save(address);
        return addressMapper.toResponse(savedAddress);

    }



    @Override
    public List<AddressResponse> getAllAddresses(Long userId) {

        // Check if the user exists
        findUserById(userId);

        List<Address> addresses = addressRepository.findByUserId(userId);

        return addresses.stream()
                .map(addressMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public AddressResponse updateAddress(Long userId, Long addressId, AddressRequest request) {

        // Check if the user exists
        findUserById(userId);

        // Find the address belonging to this user
        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new AddressNotFoundException("Address not found with id: " + addressId));

        // If user wants this address as default,
        // remove the previous default address
        if (request.isDefaultAddress()) {
            removeCurrentDefaultAddress(userId);
        }

        // Update existing entity
        addressMapper.updateAddressFromRequest(request, address);

        address.setDefaultAddress(request.isDefaultAddress());

        Address savedAddress = addressRepository.save(address);

        return addressMapper.toResponse(savedAddress);
    }

    @Override
    public void deleteAddress(Long userId, Long addressId) {

        Address address = addressRepository.findByIdAndUserId(addressId, userId)
                .orElseThrow(() -> new AddressNotFoundException("Address not found with id: " + addressId));

        addressRepository.delete(address);
    }

    private User findUserById(Long userId) {
       return userRepository.findById(userId)
               .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

    }

    private void removeCurrentDefaultAddress(Long userId) {

        addressRepository.findByUserIdAndDefaultAddressTrue(userId)
                .ifPresent(address -> {
                    address.setDefaultAddress(false);
                    addressRepository.save(address);
                });
    }


}
