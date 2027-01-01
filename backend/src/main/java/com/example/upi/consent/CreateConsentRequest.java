package com.example.upi.consent;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.UUID;

public record CreateConsentRequest(
        @NotNull UUID accountId,
        @NotBlank @Size(max = 300) String purpose,
        @NotNull @Future Instant validUntil
) { }
