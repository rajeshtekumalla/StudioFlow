package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity @Table(name="payments", indexes=@Index(name="idx_payments_project", columnList="project_id"))
public class Payment {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="project_id", nullable=false) private Project project;
    @Column(nullable=false, precision=14, scale=2) private BigDecimal amount;
    @Column(name="paid_at", nullable=false) private LocalDate paidAt;
    @Column(length=500) private String note;
    @PrePersist void defaultDate(){if(paidAt==null)paidAt=LocalDate.now();}
    public Payment() {}
    public Long getId(){return id;} public Project getProject(){return project;} public void setProject(Project v){project=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public LocalDate getPaidAt(){return paidAt;} public void setPaidAt(LocalDate v){paidAt=v;}
    public String getNote(){return note;} public void setNote(String v){note=v;}
}
