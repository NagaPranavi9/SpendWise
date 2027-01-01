package com.example.upi.analytics;

public record CategorySpending(
        String category,
        long amountPaise,
        long transactionCount,
        double percentage
) { }
