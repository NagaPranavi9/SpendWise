package com.example.upi.consent;

import java.time.Instant;
import java.util.UUID;

public record ConsentResponse(
        UUID id,
        UUID accountId,
        String providerName,
        String purpose,
        Instant validUntil,
        ConsentStatus status,
        Instant createdAt,
        Instant revokedAt
) {
    public static ConsentResponse from(Consent consent) {
        return new ConsentResponse(
                consent.getId(), consent.getAccount().getId(),
                consent.getAccount().getProviderName(), consent.getPurpose(),
                consent.getValidUntil(), consent.getStatus(),
                consent.getCreatedAt(), consent.getRevokedAt()
        );
    }
}
