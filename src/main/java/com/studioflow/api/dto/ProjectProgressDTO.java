package com.studioflow.api.dto;
public record ProjectProgressDTO(Long projectId,long totalTasks,long completedTasks,int completionPercentage) {}
