package com.example.upi.analytics;

public interface MonthlySpendingProjection {
    Integer getYear();
    Integer getMonth();
    Long getAmountPaise();
    Long getTransactionCount();
}
