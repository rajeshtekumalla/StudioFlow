package com.studioflow.api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="clients", indexes=@Index(name="idx_clients_full_name", columnList="full_name"))
public class Client {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="full_name", nullable=false, length=120) private String fullName;
    @Column(nullable=false, unique=true, length=254) private String email;
    @Column(name="phone_number", nullable=false, length=30) private String phoneNumber;
    @Column(length=500) private String address;
    @Column(name="created_at", nullable=false, updatable=false) private LocalDateTime createdAt;
    @Column(name="updated_at", nullable=false) private LocalDateTime updatedAt;
    @OneToMany(mappedBy="client", fetch=FetchType.LAZY) private List<Project> projects = new ArrayList<>();
    @PrePersist void createTimestamps(){ var now=LocalDateTime.now(); createdAt=now; updatedAt=now; }
    @PreUpdate void updateTimestamp(){ updatedAt=LocalDateTime.now(); }
    public Client() {}
    public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPhoneNumber(){return phoneNumber;} public void setPhoneNumber(String v){phoneNumber=v;}
    public String getAddress(){return address;} public void setAddress(String v){address=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;}
}
