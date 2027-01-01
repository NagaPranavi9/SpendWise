package com.example.upi.account;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ConnectAccountRequest(
        @NotBlank @Size(max = 100) String providerName,
        @NotBlank @Size(max = 120) String accountName,
        @NotBlank @Size(max = 40) String accountType,
        @NotBlank
        @Pattern(regexp = "^[*Xx0-9 -]{4,30}$", message = "Use a masked account number; do not submit full account credentials")
        String maskedAccountNumber,
        @NotBlank @Pattern(regexp = "^[A-Z]{3}$", message = "Currency must be a 3-letter uppercase code")
        String currency
) {
}
