package com.example.upi.category;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    List<Category> findAllByUserIdOrderByTypeAscNameAsc(UUID userId);
    Optional<Category> findByIdAndUserId(UUID id, UUID userId);
    boolean existsByUserIdAndNameIgnoreCaseAndType(UUID userId, String name, CategoryType type);
    boolean existsByUserIdAndNameIgnoreCaseAndTypeAndIdNot(UUID userId, String name, CategoryType type, UUID id);
}
