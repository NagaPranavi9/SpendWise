package com.example.upi.integration;
import jakarta.validation.constraints.NotBlank; import jakarta.validation.constraints.NotNull; import java.util.UUID;
public record AccountConnectionRequest(@NotNull UUID userId,@NotBlank String providerName,@NotBlank String accountName,@NotBlank String accountType,@NotBlank String maskedAccountNumber,@NotBlank String currency){}
