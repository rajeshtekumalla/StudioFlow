package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="client_feedback", indexes=@Index(name="idx_feedback_project", columnList="project_id"))
public class ClientFeedback {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="project_id", nullable=false) private Project project;
    @Column(nullable=false) private int rating;
    @Column(length=2000) private String comment;
    @Column(name="created_at", nullable=false, updatable=false) private LocalDateTime createdAt;
    @PrePersist void timestamp(){createdAt=LocalDateTime.now();}
    public ClientFeedback() {}
    public Long getId(){return id;} public Project getProject(){return project;} public void setProject(Project v){project=v;}
    public int getRating(){return rating;} public void setRating(int v){rating=v;}
    public String getComment(){return comment;} public void setComment(String v){comment=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
