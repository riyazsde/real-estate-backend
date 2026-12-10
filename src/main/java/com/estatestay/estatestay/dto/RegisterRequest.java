package com.estatestay.estatestay.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

    @NotBlank(message = "First name is required")
    @Size(max=100)
    String firstName,

    @Size(max=100)
    String lastName,
    @NotBlank(message = "Email is required")
    @Size(max=100)
    String email,
    @NotBlank(message = "Password is required")
    String password,
    String phone
) {
}