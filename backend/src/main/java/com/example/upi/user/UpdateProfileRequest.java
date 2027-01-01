package com.example.upi.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateProfileRequest(
        @NotBlank(message = "Full name is required")
        @Size(max = 120, message = "Full name cannot exceed 120 characters")
        String fullName,

        @Email(message = "Email must be valid")
        @Size(max = 180, message = "Email cannot exceed 180 characters")
        String email
) {
}
