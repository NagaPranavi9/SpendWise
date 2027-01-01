package com.example.upi.merchant;

import java.time.Instant;

public interface MerchantSummaryProjection {
    String getMerchant();
    Long getTotalSpentPaise();
    Long getTransactionCount();
    Instant getLastTransactionAt();
}
