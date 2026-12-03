package com.studioflow.api.dto;
import java.math.BigDecimal;
public record ProjectFinancialSummaryDTO(Long projectId,BigDecimal budget,BigDecimal totalPayments,BigDecimal outstandingPayment,BigDecimal totalExpenses,BigDecimal budgetRemaining) {}
