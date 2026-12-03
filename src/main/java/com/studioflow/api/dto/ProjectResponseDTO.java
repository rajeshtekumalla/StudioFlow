package com.studioflow.api.dto;
import com.studioflow.api.entity.*;
import java.math.BigDecimal;
import java.time.*;
public record ProjectResponseDTO(Long id,String projectName,String description,Long clientId,String clientName,ProjectType projectType,ProjectStatus projectStatus,BigDecimal estimatedBudget,LocalDate startDate,LocalDate expectedEndDate,LocalDateTime createdAt,LocalDateTime updatedAt) {}
