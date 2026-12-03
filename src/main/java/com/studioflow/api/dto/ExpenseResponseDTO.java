package com.studioflow.api.dto;
import java.math.BigDecimal; import java.time.LocalDate;
public record ExpenseResponseDTO(Long id,Long projectId,BigDecimal amount,String category,LocalDate spentAt,String note) {}
