package com.studioflow.api.dto;
import com.studioflow.api.entity.TaskStatus; import jakarta.validation.constraints.*; import java.time.LocalDate;
public record TaskRequestDTO(@NotBlank @Size(max=160) String title,@Size(max=2000) String description,TaskStatus status,LocalDate dueDate) {}
