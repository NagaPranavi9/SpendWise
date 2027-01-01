package com.example.upi.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.UUID;

public record CreateTransactionRequest(
        @NotNull UUID accountId,
        @Size(max = 160) String externalId,
        @NotNull TransactionSource source,
        @NotBlank @Size(max = 180) String merchant,
        @NotBlank @Size(max = 100) String category,
        @Positive long amountPaise,
        @NotNull TransactionDirection direction,
        @Size(max = 100) String referenceNumber,
        @Size(max = 500) String notes,
        @NotNull Instant occurredAt
) { }
