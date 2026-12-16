package com.example.complaint_management.dto;

import com.example.complaint_management.enums.ComplaintStatus;

import jakarta.validation.constraints.NotNull;

public class StatusUpdateRequest {

    @NotNull
    private ComplaintStatus status;

    private String remarks;

    public StatusUpdateRequest() {
    }

    public ComplaintStatus getStatus() { return status; }
    public void setStatus(ComplaintStatus status) { this.status = status; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}