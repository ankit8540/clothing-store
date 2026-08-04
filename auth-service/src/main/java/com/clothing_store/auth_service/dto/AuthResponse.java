package com.clothing_store.auth_service.dto;

import com.clothing_store.auth_service.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String accessToken;

    private String refreshToken;

    @Builder.Default
    private String tokenType = "Bearer";

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Role role;
}
