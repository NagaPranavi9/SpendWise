package com.example.upi.analytics;

import com.example.upi.transaction.TransactionDirection;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class AnalyticsService {

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Kolkata");
    private final AnalyticsRepository repository;

    public AnalyticsService(AnalyticsRepository repository) {
        this.repository = repository;
    }

    public SpendingSummary getSummary(UUID userId, LocalDate from, LocalDate to) {
        DateRange range = resolveRange(from, to);
        long income = value(repository.sumAmount(userId, TransactionDirection.CREDIT,
                range.from(), range.to()));
        long expense = value(repository.sumAmount(userId, TransactionDirection.DEBIT,
                range.from(), range.to()));
        long count = value(repository.countTransactions(userId, range.from(), range.to()));
        return new SpendingSummary("INR", income, expense, income - expense, count);
    }

    public List<MonthlySpending> getMonthlySpending(UUID userId, int months) {
        if (months < 1 || months > 24) {
            throw new IllegalArgumentException("months must be between 1 and 24");
        }
        LocalDate currentMonth = LocalDate.now(BUSINESS_ZONE).withDayOfMonth(1);
        LocalDate firstMonth = currentMonth.minusMonths(months - 1L);
        Instant from = firstMonth.atStartOfDay(BUSINESS_ZONE).toInstant();
        Instant to = currentMonth.plusMonths(1).atStartOfDay(BUSINESS_ZONE).toInstant();
        return repository.findMonthlySpending(userId, TransactionDirection.DEBIT, from, to)
                .stream()
                .map(row -> new MonthlySpending(row.getYear(), row.getMonth(),
                        value(row.getAmountPaise()), value(row.getTransactionCount())))
                .toList();
    }

    public List<CategorySpending> getCategorySpending(UUID userId, LocalDate from, LocalDate to) {
        DateRange range = resolveRange(from, to);
        List<CategorySpendingProjection> rows = repository.findCategorySpending(
                userId, TransactionDirection.DEBIT, range.from(), range.to());
        long total = rows.stream().mapToLong(row -> value(row.getAmountPaise())).sum();
        return rows.stream().map(row -> {
            long amount = value(row.getAmountPaise());
            double percentage = total == 0 ? 0.0 : amount * 100.0 / total;
            return new CategorySpending(row.getCategory(), amount,
                    value(row.getTransactionCount()), Math.round(percentage * 100.0) / 100.0);
        }).toList();
    }

    private DateRange resolveRange(LocalDate from, LocalDate to) {
        LocalDate end = to == null ? LocalDate.now(BUSINESS_ZONE) : to;
        LocalDate start = from == null ? end.withDayOfMonth(1) : from;
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("from must be on or before to");
        }
        return new DateRange(start.atStartOfDay(BUSINESS_ZONE).toInstant(),
                end.plusDays(1).atStartOfDay(BUSINESS_ZONE).toInstant());
    }

    private long value(Long number) {
        return number == null ? 0L : number;
    }

    private record DateRange(Instant from, Instant to) { }
}
