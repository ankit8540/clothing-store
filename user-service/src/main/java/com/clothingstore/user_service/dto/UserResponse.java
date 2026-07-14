package com.clothingstore.user_service.dto;

import lombok.*;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private List<AddressResponse> addresses;

    private Instant createdAt;

    private Instant updatedAt;
}
