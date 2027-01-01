package com.example.upi.analytics;

import com.example.upi.transaction.Transaction;
import com.example.upi.transaction.TransactionDirection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface AnalyticsRepository extends Repository<Transaction, UUID> {

    @Query("""
            select coalesce(sum(t.amountPaise), 0)
            from Transaction t
            where t.user.id = :userId
              and t.direction = :direction
              and t.occurredAt >= :from
              and t.occurredAt < :to
            """)
    Long sumAmount(@Param("userId") UUID userId,
                   @Param("direction") TransactionDirection direction,
                   @Param("from") Instant from,
                   @Param("to") Instant to);

    @Query("""
            select count(t.id)
            from Transaction t
            where t.user.id = :userId
              and t.occurredAt >= :from
              and t.occurredAt < :to
            """)
    Long countTransactions(@Param("userId") UUID userId,
                           @Param("from") Instant from,
                           @Param("to") Instant to);

    @Query("""
            select t.category as category, coalesce(sum(t.amountPaise), 0) as amountPaise,
                   count(t.id) as transactionCount
            from Transaction t
            where t.user.id = :userId
              and t.direction = :direction
              and t.occurredAt >= :from
              and t.occurredAt < :to
            group by t.category
            order by sum(t.amountPaise) desc
            """)
    List<CategorySpendingProjection> findCategorySpending(
            @Param("userId") UUID userId,
            @Param("direction") TransactionDirection direction,
            @Param("from") Instant from,
            @Param("to") Instant to);

    @Query("""
            select year(t.occurredAt) as year, month(t.occurredAt) as month,
                   coalesce(sum(t.amountPaise), 0) as amountPaise,
                   count(t.id) as transactionCount
            from Transaction t
            where t.user.id = :userId
              and t.direction = :direction
              and t.occurredAt >= :from
              and t.occurredAt < :to
            group by year(t.occurredAt), month(t.occurredAt)
            order by year(t.occurredAt), month(t.occurredAt)
            """)
    List<MonthlySpendingProjection> findMonthlySpending(
            @Param("userId") UUID userId,
            @Param("direction") TransactionDirection direction,
            @Param("from") Instant from,
            @Param("to") Instant to);
}
