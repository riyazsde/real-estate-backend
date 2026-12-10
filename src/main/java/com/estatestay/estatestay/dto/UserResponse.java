package com.estatestay.estatestay.dto;
import com.estatestay.estatestay.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
    UUID id,
    String firstName,
    String lastName,
    String email,
    String phone,
    UserRole role,
    LocalDateTime createdAt
) {

}
   

    

