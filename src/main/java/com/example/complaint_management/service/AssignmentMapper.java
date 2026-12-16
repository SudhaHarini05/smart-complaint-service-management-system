package com.example.complaint_management.service;

import org.springframework.stereotype.Component;

import com.example.complaint_management.dto.AssignmentResponse;
import com.example.complaint_management.entity.Assignment;

@Component
public class AssignmentMapper {

    public AssignmentResponse toResponse(Assignment assignment) {

        return new AssignmentResponse(
                assignment.getId(),
                assignment.getComplaint().getId(),
                assignment.getComplaint().getTitle(),
                assignment.getStaff().getId(),
                assignment.getStaff().getUser().getName(),
                assignment.getAssignedBy().getName(),
                assignment.getAssignedAt(),
                assignment.getRemarks(),
                assignment.getComplaint().getStatus()
        );
    }
}