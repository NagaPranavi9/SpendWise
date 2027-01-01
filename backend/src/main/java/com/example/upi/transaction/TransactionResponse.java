package com.example.upi.transaction;

import java.time.Instant;
import java.util.UUID;

public record TransactionResponse(
        UUID id,
        UUID accountId,
        String accountName,
        String externalId,
        TransactionSource source,
        String merchant,
        String category,
        long amountPaise,
        TransactionDirection direction,
        String referenceNumber,
        String notes,
        Instant occurredAt,
        Instant createdAt
) {
    public static TransactionResponse from(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getAccount().getAccountName(),
                transaction.getExternalId(),
                transaction.getSource(),
                transaction.getMerchant(),
                transaction.getCategory(),
                transaction.getAmountPaise(),
                transaction.getDirection(),
                transaction.getReferenceNumber(),
                transaction.getNotes(),
                transaction.getOccurredAt(),
                transaction.getCreatedAt()
        );
    }
}
