package com.example.upi.merchant;

import java.time.Instant;

public record MerchantSummary(
        String merchant,
        long totalSpentPaise,
        long transactionCount,
        Instant lastTransactionAt
) {
}
