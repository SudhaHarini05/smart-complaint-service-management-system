package com.example.complaint_management.dto;

import java.time.LocalDateTime;

import com.example.complaint_management.enums.ComplaintStatus;

public class AssignmentResponse {

    private Long id;
    private Long complaintId;
    private String complaintTitle;
    private Long staffId;
    private String staffName;
    private String assignedBy;
    private LocalDateTime assignedAt;
    private String remarks;
    private ComplaintStatus status;

    public AssignmentResponse(
            Long id,
            Long complaintId,
            String complaintTitle,
            Long staffId,
            String staffName,
            String assignedBy,
            LocalDateTime assignedAt,
            String remarks,
            ComplaintStatus status) {

        this.id = id;
        this.complaintId = complaintId;
        this.complaintTitle = complaintTitle;
        this.staffId = staffId;
        this.staffName = staffName;
        this.assignedBy = assignedBy;
        this.assignedAt = assignedAt;
        this.remarks = remarks;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getComplaintId() {
        return complaintId;
    }

    public String getComplaintTitle() {
        return complaintTitle;
    }

    public Long getStaffId() {
        return staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public ComplaintStatus getStatus() {
        return status;
    }
}