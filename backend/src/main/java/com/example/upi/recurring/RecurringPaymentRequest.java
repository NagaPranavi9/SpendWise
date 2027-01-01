package com.example.upi.recurring;
import jakarta.validation.constraints.*; import java.time.LocalDate; import java.util.UUID;
public record RecurringPaymentRequest(UUID accountId,@NotBlank @Size(max=180) String merchant,@NotBlank @Size(max=100) String category,@Positive long amountPaise,@NotNull RecurringFrequency frequency,@NotNull LocalDate nextDueDate){}
