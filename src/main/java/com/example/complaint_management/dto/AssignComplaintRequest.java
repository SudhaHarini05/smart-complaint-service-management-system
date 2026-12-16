package com.example.complaint_management.dto;

import jakarta.validation.constraints.NotNull;

public class AssignComplaintRequest {

    @NotNull
    private Long staffId;

    private String remarks;

    public AssignComplaintRequest() {
    }

    public Long getStaffId() {
        return staffId;
    }

    public void setStaffId(Long staffId) {
        this.staffId = staffId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}