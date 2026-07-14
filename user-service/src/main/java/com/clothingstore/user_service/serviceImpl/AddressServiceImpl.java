package com.clothingstore.user_service.serviceImpl;

import com.clothingstore.user_service.dto.AddressRequest;
import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.entity.Address;
import com.clothingstore.user_service.entity.User;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.repository.UserRepository;
import com.clothingstore.user_service.service.AddressService;
import com.clothingstore.user_service.utility.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    private final AddressMapper addressMapper;

    @Override
    public AddressResponse addAddress(Long userId, AddressRequest request) {
        User user = findByUserId(userId);

        // If this is the first address, make it default

        boolean isFirstAddress = addressRepository.findByUserId(userId).isEmpty();


        if(request.isDefaultAddress()){
            removeCurrentDefaultAddress(userId);
        }

        System.out.println("Total addresses = " + addressRepository.findByUserId(userId).size());
        System.out.println("Is first address = " + isFirstAddress);

            Address address = Address.builder()
                    .fullName(request.getRecipientName())
                    .mobileNumber(request.getRecipientPhone())
                    .houseNo(request.getHouseNo())
                    .street(request.getStreet())
                    .landmark(request.getLandmark())
                    .city(request.getCity())
                    .state(request.getState())
                    .country(request.getCountry())
                    .zipCode(request.getPostalCode())
                    .addressType(request.getAddressType())
                    .defaultAddress(isFirstAddress || request.isDefaultAddress())
                    .user(user)
                    .build();
        Address savedAddress = addressRepository.save(address);
        return addressMapper.toResponse(savedAddress);

    }

    private void removeCurrentDefaultAddress(Long userId) {
        addressRepository.findByUserId(userId)
                .stream()
                .filter(Address :: isDefaultAddress)
                .forEach(address -> {
                    address.setDefaultAddress(false);
                     addressRepository.save(address);
                });
    }

    public User findByUserId(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return user;
    }

    public List<AddressResponse> getAllAddresses(){
        List<Address> addresses = addressRepository.findAll();

        return addresses.stream()
                .map(addressMapper::toResponse)
                .toList();
    }


}
