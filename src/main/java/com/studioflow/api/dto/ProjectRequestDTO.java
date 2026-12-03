package com.studioflow.api.dto;
import com.studioflow.api.entity.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public record ProjectRequestDTO(@NotBlank @Size(max=160) String projectName,@Size(max=2000) String description,@NotNull Long clientId,@NotNull ProjectType projectType,ProjectStatus projectStatus,@PositiveOrZero @Digits(integer=12,fraction=2) BigDecimal estimatedBudget,LocalDate startDate,LocalDate expectedEndDate) {}
