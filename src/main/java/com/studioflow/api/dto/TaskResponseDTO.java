package com.studioflow.api.dto;
import com.studioflow.api.entity.TaskStatus; import java.time.*;
public record TaskResponseDTO(Long id,Long projectId,String title,String description,TaskStatus status,LocalDate dueDate,LocalDateTime createdAt,LocalDateTime updatedAt) {}
