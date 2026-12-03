package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="projects", indexes={@Index(name="idx_projects_client",columnList="client_id"),@Index(name="idx_projects_status",columnList="project_status"),@Index(name="idx_projects_type",columnList="project_type"),@Index(name="idx_projects_name",columnList="project_name"),@Index(name="idx_projects_created",columnList="created_at")})
public class Project {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="project_name",nullable=false,length=160) private String projectName;
    @Column(length=2000) private String description;
    @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="client_id",nullable=false) private Client client;
    @Enumerated(EnumType.STRING) @Column(name="project_type",nullable=false,length=20) private ProjectType projectType;
    @Enumerated(EnumType.STRING) @Column(name="project_status",nullable=false,length=20) private ProjectStatus projectStatus;
    @Column(name="estimated_budget",precision=14,scale=2) private BigDecimal estimatedBudget;
    @Column(name="start_date") private LocalDate startDate;
    @Column(name="expected_end_date") private LocalDate expectedEndDate;
    @Column(name="created_at",nullable=false,updatable=false) private LocalDateTime createdAt;
    @Column(name="updated_at",nullable=false) private LocalDateTime updatedAt;
    @PrePersist void createTimestamps(){var now=LocalDateTime.now();createdAt=now;updatedAt=now;}
    @PreUpdate void updateTimestamp(){updatedAt=LocalDateTime.now();}
    public Project() {}
    public Long getId(){return id;} public String getProjectName(){return projectName;} public void setProjectName(String v){projectName=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public Client getClient(){return client;} public void setClient(Client v){client=v;}
    public ProjectType getProjectType(){return projectType;} public void setProjectType(ProjectType v){projectType=v;}
    public ProjectStatus getProjectStatus(){return projectStatus;} public void setProjectStatus(ProjectStatus v){projectStatus=v;}
    public BigDecimal getEstimatedBudget(){return estimatedBudget;} public void setEstimatedBudget(BigDecimal v){estimatedBudget=v;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
    public LocalDate getExpectedEndDate(){return expectedEndDate;} public void setExpectedEndDate(LocalDate v){expectedEndDate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
