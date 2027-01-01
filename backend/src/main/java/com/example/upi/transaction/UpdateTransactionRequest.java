package com.example.upi.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTransactionRequest(
        @NotBlank @Size(max = 180) String merchant,
        @NotBlank @Size(max = 100) String category,
        @Size(max = 500) String notes
) { }
