package com.example.upi.consent;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsentRepository extends JpaRepository<Consent, UUID> {
    List<Consent> findAllByUser_IdOrderByCreatedAtDesc(UUID userId);
    Optional<Consent> findByIdAndUser_Id(UUID id, UUID userId);
}
