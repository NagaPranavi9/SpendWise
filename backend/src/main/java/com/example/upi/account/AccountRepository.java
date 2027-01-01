package com.example.upi.account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    List<Account> findAllByUser_IdOrderByCreatedAtDesc(UUID userId);
    Optional<Account> findByIdAndUser_Id(UUID accountId, UUID userId);
    boolean existsByUser_IdAndProviderNameAndMaskedAccountNumber(
            UUID userId, String providerName, String maskedAccountNumber);
}
