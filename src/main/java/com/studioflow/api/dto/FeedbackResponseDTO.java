package com.studioflow.api.dto;
import java.time.LocalDateTime;
public record FeedbackResponseDTO(Long id,Long projectId,int rating,String comment,LocalDateTime createdAt) {}
