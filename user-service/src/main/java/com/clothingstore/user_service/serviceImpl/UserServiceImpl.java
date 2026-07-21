package com.clothingstore.user_service.serviceImpl;

import com.clothingstore.user_service.dto.UserRequest;
import com.clothingstore.user_service.dto.UserResponse;
import com.clothingstore.user_service.entity.User;
import com.clothingstore.user_service.exception.EmailAlreadyExistsException;
import com.clothingstore.user_service.exception.PhoneAlreadyExistsException;
import com.clothingstore.user_service.exception.UserNotFoundException;
import com.clothingstore.user_service.mapper.AddressMapper;
import com.clothingstore.user_service.mapper.UserMapper;
import com.clothingstore.user_service.repository.AddressRepository;
import com.clothingstore.user_service.repository.UserRepository;
import com.clothingstore.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

   private final UserRepository userRepository;


   private final AddressRepository  addressRepository;

   private final AddressMapper addressMapper;

   private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already exists: " + request.getEmail());
        }

        if (userRepository.existsByPhone(request.getPhone())) {
            throw new PhoneAlreadyExistsException(
                    "Phone number already exists: " + request.getPhone());
        }


        User user = userMapper.toEntity(request);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);

    }

    public UserResponse getUsersById(Long id){
        User user = userRepository.findById(id).orElseThrow(() ->
                new UserNotFoundException("User not found with id: " + id));
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse updateUser(Long userId, UserRequest userRequest) {
        User user = userRepository.findById(userId).orElseThrow(() ->
                new UserNotFoundException("User not found with id: " + userId));

        userMapper.updateUserFromRequest(userRequest, user);

        User savedUser = userRepository.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    public void deleteUser(Long userId) {
       userRepository.findById(userId).orElseThrow(() ->
               new UserNotFoundException("User not found with id: " + userId));

        userRepository.deleteById(userId);
    }



}
