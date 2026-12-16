package com.example.complaint_management.dto;

public class StaffResponse {

    private Long staffId;
    private Long userId;
    private String name;
    private String email;
    private String department;
    private String designation;

    public StaffResponse(Long staffId, Long userId, String name,
                         String email, String department, String designation) {
        this.staffId = staffId;
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.designation = designation;
    }

    public Long getStaffId() {
        return staffId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }
}