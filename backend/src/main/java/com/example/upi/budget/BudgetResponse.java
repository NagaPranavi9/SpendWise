package com.example.upi.budget;
import java.time.LocalDate; import java.util.UUID;
public record BudgetResponse(UUID id,String category,long limitPaise,LocalDate monthStart) {
 static BudgetResponse from(Budget b){return new BudgetResponse(b.getId(),b.getCategory(),b.getLimitPaise(),b.getMonthStart());}
}
