package com.example.upi.transaction;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TransactionRepository extends JpaRepository<Transaction, UUID>,
        JpaSpecificationExecutor<Transaction> {
    List<Transaction> findByUserIdOrderByOccurredAtDesc(UUID userId);
    Optional<Transaction> findByIdAndUserId(UUID id, UUID userId);
    boolean existsBySourceAndExternalIdAndAccountId(
            TransactionSource source, String externalId, UUID accountId);
    List<Transaction> findByUserIdAndOccurredAtGreaterThanEqualAndOccurredAtLessThan(
            UUID userId, Instant from, Instant to);
}
