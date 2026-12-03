package com.studioflow.api.dto;
import java.math.BigDecimal; import java.time.LocalDate;
public record PaymentResponseDTO(Long id,Long projectId,BigDecimal amount,LocalDate paidAt,String note) {}
