package com.example.complaint_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.complaint_management.dto.AssignComplaintRequest;
import com.example.complaint_management.dto.AssignmentResponse;
import com.example.complaint_management.entity.Assignment;
import com.example.complaint_management.service.AssignmentMapper;
import com.example.complaint_management.service.AssignmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final AssignmentMapper assignmentMapper;

    public AssignmentController(
            AssignmentService assignmentService,
            AssignmentMapper assignmentMapper) {

        this.assignmentService = assignmentService;
        this.assignmentMapper = assignmentMapper;
    }

    // ADMIN: Assign complaint to staff
    @PostMapping("/assign/{complaintId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AssignmentResponse> assignComplaint(
            @PathVariable Long complaintId,
            @Valid @RequestBody AssignComplaintRequest request,
            Authentication authentication) {

        Assignment assignment = assignmentService.assignComplaint(
                complaintId,
                authentication.getName(),
                request
        );

        return ResponseEntity.ok(
                assignmentMapper.toResponse(assignment)
        );
    }

    // STAFF: View assigned complaints with latest status
    @GetMapping("/my")
    @PreAuthorize("hasRole('STAFF')")
    public List<AssignmentResponse> getMyAssignments(
            Authentication authentication) {

        return assignmentService
                .getStaffAssignments(authentication.getName())
                .stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }
}
