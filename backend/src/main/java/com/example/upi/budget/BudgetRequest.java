package com.example.upi.budget;
import jakarta.validation.constraints.NotBlank; import jakarta.validation.constraints.NotNull; import jakarta.validation.constraints.Positive; import jakarta.validation.constraints.Size; import java.time.LocalDate;
public record BudgetRequest(@NotBlank @Size(max=100) String category,@Positive long limitPaise,@NotNull LocalDate monthStart) {}
