package com.example.upi.analytics;

public interface CategorySpendingProjection {
    String getCategory();
    Long getAmountPaise();
    Long getTransactionCount();
}
