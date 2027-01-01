package com.example.upi.analytics;

public record MonthlySpending(
        int year,
        int month,
        long amountPaise,
        long transactionCount
) { }
