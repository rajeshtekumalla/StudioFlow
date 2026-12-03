package com.studioflow.api.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDate;
public record PaymentRequestDTO(@NotNull @Positive @Digits(integer=12,fraction=2) BigDecimal amount,LocalDate paidAt,@Size(max=500) String note) {}
