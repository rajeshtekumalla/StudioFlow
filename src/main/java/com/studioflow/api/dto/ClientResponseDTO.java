package com.studioflow.api.dto;
import java.time.LocalDateTime;
public record ClientResponseDTO(Long id,String fullName,String email,String phoneNumber,String address,LocalDateTime createdAt,LocalDateTime updatedAt) {}
