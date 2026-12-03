package com.studioflow.api.dto;
import jakarta.validation.constraints.*;
public record ClientRequestDTO(@NotBlank @Size(max=120) String fullName, @NotBlank @Email @Size(max=254) String email, @NotBlank @Size(max=30) String phoneNumber, @Size(max=500) String address) {}
