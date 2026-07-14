package com.clothingstore.user_service.dto;

import lombok.*;

import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequest {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

}
