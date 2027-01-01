package com.example.upi.analytics;

public record SpendingSummary(
        String currency,
        long incomePaise,
        long expensePaise,
        long balancePaise,
        long transactionCount
) { }
