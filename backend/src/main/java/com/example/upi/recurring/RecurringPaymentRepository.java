package com.example.upi.recurring;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional; import java.util.UUID;
public interface RecurringPaymentRepository extends JpaRepository<RecurringPayment,UUID>{List<RecurringPayment> findAllByUserIdOrderByNextDueDateAsc(UUID userId); Optional<RecurringPayment> findByIdAndUserId(UUID id,UUID userId);}
