package com.studioflow.api.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDate;
public record ExpenseRequestDTO(@NotNull @Positive @Digits(integer=12,fraction=2) BigDecimal amount,@NotBlank @Size(max=120) String category,LocalDate spentAt,@Size(max=500) String note) {}
