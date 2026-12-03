package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="expenses", indexes=@Index(name="idx_expenses_project", columnList="project_id"))
public class Expense {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="project_id", nullable=false) private Project project;
    @Column(nullable=false, precision=14, scale=2) private BigDecimal amount;
    @Column(nullable=false, length=120) private String category;
    @Column(name="spent_at", nullable=false) private LocalDate spentAt;
    @Column(length=500) private String note;
    @PrePersist void defaultDate(){if(spentAt==null)spentAt=LocalDate.now();}
    public Expense() {}
    public Long getId(){return id;} public Project getProject(){return project;} public void setProject(Project v){project=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public LocalDate getSpentAt(){return spentAt;} public void setSpentAt(LocalDate v){spentAt=v;}
    public String getNote(){return note;} public void setNote(String v){note=v;}
}
