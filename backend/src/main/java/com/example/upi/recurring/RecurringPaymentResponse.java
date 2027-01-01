package com.example.upi.recurring;
import java.time.LocalDate; import java.util.UUID;
public record RecurringPaymentResponse(UUID id,UUID accountId,String merchant,String category,long amountPaise,RecurringFrequency frequency,LocalDate nextDueDate,boolean active){static RecurringPaymentResponse from(RecurringPayment r){return new RecurringPaymentResponse(r.getId(),r.getAccount()==null?null:r.getAccount().getId(),r.getMerchant(),r.getCategory(),r.getAmountPaise(),r.getFrequency(),r.getNextDueDate(),r.isActive());}}
