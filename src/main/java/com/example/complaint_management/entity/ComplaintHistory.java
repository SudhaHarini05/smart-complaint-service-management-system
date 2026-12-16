package com.example.complaint_management.entity;

import java.time.LocalDateTime;

import com.example.complaint_management.enums.ComplaintStatus;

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

@Entity
@Table(name = "complaint_history")
public class ComplaintHistory {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "complaint_id", nullable = false)
private Complaint complaint;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "updated_by", nullable = false)
private User updatedBy;

@Enumerated(EnumType.STRING)
private ComplaintStatus previousStatus;

@Enumerated(EnumType.STRING)
@Column(nullable = false)
private ComplaintStatus newStatus;

@Column(columnDefinition = "TEXT")
private String remarks;

@Column(nullable = false, updatable = false)
private LocalDateTime changedAt = LocalDateTime.now();

public ComplaintHistory() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public Complaint getComplaint() {
    return complaint;
}

public void setComplaint(Complaint complaint) {
    this.complaint = complaint;
}

public User getUpdatedBy() {
    return updatedBy;
}

public void setUpdatedBy(User updatedBy) {
    this.updatedBy = updatedBy;
}

public ComplaintStatus getPreviousStatus() {
    return previousStatus;
}

public void setPreviousStatus(ComplaintStatus previousStatus) {
    this.previousStatus = previousStatus;
}

public ComplaintStatus getNewStatus() {
    return newStatus;
}

public void setNewStatus(ComplaintStatus newStatus) {
    this.newStatus = newStatus;
}

public String getRemarks() {
    return remarks;
}

public void setRemarks(String remarks) {
    this.remarks = remarks;
}

public LocalDateTime getChangedAt() {
    return changedAt;
}

}