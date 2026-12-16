package com.example.complaint_management.entity;

import java.time.LocalDateTime;

import com.example.complaint_management.enums.ComplaintStatus;
import com.example.complaint_management.enums.Priority;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "complaints")
public class Complaint {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@NotBlank(message = "Title is required")
@Column(nullable = false)
private String title;

@NotBlank(message = "Description is required")
@Column(nullable = false, columnDefinition = "TEXT")
private String description;

private String category;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private ComplaintStatus status = ComplaintStatus.SUBMITTED;

@Enumerated(EnumType.STRING)
private Priority priority = Priority.MEDIUM;

@Column(nullable = false, updatable = false)
private LocalDateTime createdAt = LocalDateTime.now();

private LocalDateTime updatedAt;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private User user;

public Complaint() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public String getCategory() {
    return category;
}

public void setCategory(String category) {
    this.category = category;
}

public ComplaintStatus getStatus() {
    return status;
}

public void setStatus(ComplaintStatus status) {
    this.status = status;
}

public Priority getPriority() {
    return priority;
}

public void setPriority(Priority priority) {
    this.priority = priority;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}

public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
}

public User getUser() {
    return user;
}

public void setUser(User user) {
    this.user = user;
}

}