package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="project_tasks", indexes=@Index(name="idx_tasks_project", columnList="project_id"))
public class ProjectTask {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="project_id", nullable=false) private Project project;
    @Column(nullable=false, length=160) private String title;
    @Column(length=2000) private String description;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private TaskStatus status=TaskStatus.TODO;
    @Column(name="due_date") private LocalDate dueDate;
    @Column(name="created_at", nullable=false, updatable=false) private LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false) private LocalDateTime updatedAt;
    @PrePersist void createTimestamps(){var now=LocalDateTime.now();createdAt=now;updatedAt=now;}
    @PreUpdate void updateTimestamp(){updatedAt=LocalDateTime.now();}
    public ProjectTask() {}
    public Long getId(){return id;} public Project getProject(){return project;} public void setProject(Project v){project=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus v){status=v;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
