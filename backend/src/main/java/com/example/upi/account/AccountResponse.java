package com.example.upi.account;

import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
        UUID id,
        UUID userId,
        String providerName,
        String accountName,
        String accountType,
        String maskedAccountNumber,
        String currency,
        AccountStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static AccountResponse from(Account account) {
        return new AccountResponse(
                account.getId(), account.getUser().getId(), account.getProviderName(),
                account.getAccountName(), account.getAccountType(),
                account.getMaskedAccountNumber(), account.getCurrency(),
                account.getStatus(), account.getCreatedAt(), account.getUpdatedAt()
        );
    }
}
