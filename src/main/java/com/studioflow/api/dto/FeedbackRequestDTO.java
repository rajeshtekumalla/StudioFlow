package com.studioflow.api.dto;
import jakarta.validation.constraints.*;
public record FeedbackRequestDTO(@Min(1) @Max(5) int rating,@Size(max=2000) String comment) {}
