package com.rbih.taskscheduler.model;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="tasks")
public class Task {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @Column(nullable = false, length = 100)
     private String title;

     @Column(length = 500)
     private String description;

     @Enumerated(EnumType.STRING)
     @Column(nullable = false)
     private Priority priority;

     @Enumerated(EnumType.STRING)
     @Column(nullable = false)
     private Status status;

     @Column(nullable=false)
     private boolean deleted;

     @Column(nullable=false,updatable=false)
     private Instant createdAt;

     @Column(nullable=false,updatable=false)
     private Instant updatedAt;

     //Lifecycle callback
    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        this.createdAt=now;
        this.updatedAt=now;
        this.status = Status.PENDING; // enforced default
        this.deleted = false;
    }

    @PreUpdate
    protected void onUpdate(){
        Instant now =Instant.now();
        this.updatedAt=now;
    }

    //Getters
    public Instant getCreatedAt() {
        return createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
    //Setters


    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}
