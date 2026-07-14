package com.clothingstore.user_service.serviceImpl;

import com.clothingstore.user_service.dto.AddressResponse;
import com.clothingstore.user_service.dto.UserRequest;
import com.clothingstore.user_service.dto.UserResponse;
import com.clothingstore.user_service.entity.Address;
import com.clothingstore.user_service.entity.User;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.repository.UserRepository;
import com.clothingstore.user_service.service.AddressService;
import com.clothingstore.user_service.service.UserService;
import com.clothingstore.user_service.utility.AddressMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

   private final UserRepository userRepository;


   private final AddressRepository  addressRepository;

   private final AddressMapper addressMapper;

    @Override
    public UserResponse createUser(UserRequest userRequest) {

        User user = User.builder()
                .id(userRequest.getId())
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .email(userRequest.getEmail())
                .phone(userRequest.getPhone())

                .build();

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);

    }

    public UserResponse getUsersById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return mapToResponse(user);
    }

    public UserResponse mapToResponse(User user) {

        UserResponse userResponse = new UserResponse();

        List<Address> addresses = addressRepository.findByUserId(user.getId());

        List<AddressResponse> responses = addresses.stream()
                .map(addressMapper::toResponse)
                .toList();

        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());
        userResponse.setAddresses(responses);

        return userResponse;
    }
}
