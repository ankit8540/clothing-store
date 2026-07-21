package com.clothingstore.user_service.repository;

import com.clothingstore.user_service.entity.Address;
import com.clothingstore.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address,Long> {
    List<Address> findByUserId(Long userId);

    Optional<Address> findByIdAndUserId(Long addressId, Long userId);

    Optional<Address> findByUserIdAndDefaultAddressTrue(Long userId);
}
