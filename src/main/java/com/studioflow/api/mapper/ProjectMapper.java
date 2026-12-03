package com.studioflow.api.mapper;
import com.studioflow.api.dto.*; import com.studioflow.api.entity.Project; import org.springframework.stereotype.Component;
@Component public class ProjectMapper {
 public void update(Project e,ProjectRequestDTO d){e.setProjectName(d.projectName().trim());e.setDescription(d.description());e.setProjectType(d.projectType());e.setProjectStatus(d.projectStatus()==null?(e.getProjectStatus()==null?com.studioflow.api.entity.ProjectStatus.PLANNING:e.getProjectStatus()):d.projectStatus());e.setEstimatedBudget(d.estimatedBudget());e.setStartDate(d.startDate());e.setExpectedEndDate(d.expectedEndDate());}
 public ProjectResponseDTO toResponse(Project e){return new ProjectResponseDTO(e.getId(),e.getProjectName(),e.getDescription(),e.getClient().getId(),e.getClient().getFullName(),e.getProjectType(),e.getProjectStatus(),e.getEstimatedBudget(),e.getStartDate(),e.getExpectedEndDate(),e.getCreatedAt(),e.getUpdatedAt());}
}
