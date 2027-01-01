SPENDWISE ANALYTICS MODULE

FILES
- AnalyticsController.java: REST endpoints
- AnalyticsService.java: date range and totals calculations
- AnalyticsRepository.java: aggregate database queries
- SpendingSummary.java: income, expense, balance and count response
- MonthlySpending.java: month-by-month spending response
- CategorySpending.java: category totals and percentages
- CategorySpendingProjection.java and MonthlySpendingProjection.java: Spring Data query projections

INSTALL
Copy the analytics folder into:
backend/src/main/java/com/example/upi/

The Java package is com.example.upi.analytics.
This module reuses the Transaction entity and TransactionDirection enum.
No new database table or migration is required.

ENDPOINTS
GET /api/v1/analytics/summary?userId={uuid}
GET /api/v1/analytics/summary?userId={uuid}&from=2026-12-01&to=2026-12-31
GET /api/v1/analytics/monthly?userId={uuid}&months=6
GET /api/v1/analytics/categories?userId={uuid}
GET /api/v1/analytics/categories?userId={uuid}&from=2026-12-01&to=2026-12-31

Amounts are returned in paise. Convert to rupees in the frontend by dividing by 100.
All analytics are scoped to the supplied userId and use Asia/Kolkata date boundaries.
Monthly results include months with transactions; months with no transactions are omitted.
