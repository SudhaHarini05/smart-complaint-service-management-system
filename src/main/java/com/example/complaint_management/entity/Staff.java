package com.example.complaint_management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "staff")
public class Staff {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

@Column(nullable = false)
private String department;

private String designation;

@OneToOne
@JoinColumn(name = "user_id", nullable = false, unique = true)
private User user;

public Staff() {
}

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getDepartment() {
    return department;
}

public void setDepartment(String department) {
    this.department = department;
}

public String getDesignation() {
    return designation;
}

public void setDesignation(String designation) {
    this.designation = designation;
}

public User getUser() {
    return user;
}

public void setUser(User user) {
    this.user = user;
}

}