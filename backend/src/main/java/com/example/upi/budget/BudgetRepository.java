package com.example.upi.budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate; import java.util.List; import java.util.Optional; import java.util.UUID;
public interface BudgetRepository extends JpaRepository<Budget,UUID> {
 List<Budget> findAllByUserIdAndMonthStartOrderByCategoryAsc(UUID userId,LocalDate monthStart);
 Optional<Budget> findByIdAndUserId(UUID id,UUID userId);
 boolean existsByUserIdAndCategoryIgnoreCaseAndMonthStart(UUID userId,String category,LocalDate monthStart);
}
