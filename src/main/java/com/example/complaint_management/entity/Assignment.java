package com.example.complaint_management.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "assignments")
public class Assignment {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "complaint_id", nullable = false)
private Complaint complaint;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "staff_id", nullable = false)
private Staff staff;

@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "assigned_by", nullable = false)
private User assignedBy;

@Column(nullable = false, updatable = false)
private LocalDateTime assignedAt = LocalDateTime.now();

private String remarks;

public Assignment() {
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

public Staff getStaff() {
    return staff;
}

public void setStaff(Staff staff) {
    this.staff = staff;
}

public User getAssignedBy() {
    return assignedBy;
}

public void setAssignedBy(User assignedBy) {
    this.assignedBy = assignedBy;
}

public LocalDateTime getAssignedAt() {
    return assignedAt;
}

public String getRemarks() {
    return remarks;
}

public void setRemarks(String remarks) {
    this.remarks = remarks;
}

}