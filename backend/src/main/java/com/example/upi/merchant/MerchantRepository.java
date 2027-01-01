package com.example.upi.merchant;

import com.example.upi.transaction.Transaction;
import com.example.upi.transaction.TransactionDirection;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MerchantRepository extends Repository<Transaction, UUID> {

    @Query("""
            select t.merchant as merchant,
                   sum(t.amountPaise) as totalSpentPaise,
                   count(t.id) as transactionCount,
                   max(t.occurredAt) as lastTransactionAt
            from Transaction t
            where t.user.id = :userId
              and t.direction = :direction
            group by t.merchant
            order by sum(t.amountPaise) desc
            """)
    List<MerchantSummaryProjection> findMerchantSummaries(
            @Param("userId") UUID userId,
            @Param("direction") TransactionDirection direction,
            Pageable pageable
    );

    @Query("""
            select t.merchant as merchant,
                   sum(t.amountPaise) as totalSpentPaise,
                   count(t.id) as transactionCount,
                   max(t.occurredAt) as lastTransactionAt
            from Transaction t
            where t.user.id = :userId
              and t.direction = :direction
              and lower(t.merchant) = lower(:merchant)
            group by t.merchant
            """)
    List<MerchantSummaryProjection> findMerchantSummary(
            @Param("userId") UUID userId,
            @Param("direction") TransactionDirection direction,
            @Param("merchant") String merchant
    );
}
