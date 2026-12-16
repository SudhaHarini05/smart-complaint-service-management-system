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

import com.example.complaint_management.dto.ComplaintRequest;
import com.example.complaint_management.dto.ComplaintResponse;
import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.service.ComplaintMapper;
import com.example.complaint_management.service.ComplaintService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;
    private final ComplaintMapper complaintMapper;

    public ComplaintController(
            ComplaintService complaintService,
            ComplaintMapper complaintMapper) {

        this.complaintService = complaintService;
        this.complaintMapper = complaintMapper;
    }

    @PostMapping("/submit")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ComplaintResponse> submitComplaint(
            @Valid @RequestBody ComplaintRequest request,
            Authentication authentication) {

        Complaint complaint = complaintService.submitComplaint(
                authentication.getName(), request);

        return ResponseEntity.ok(
                complaintMapper.toResponse(complaint));
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<ComplaintResponse>> getUserComplaints(
            Authentication authentication) {

        List<ComplaintResponse> responses =
                complaintService.getUserComplaints(
                        authentication.getName())
                        .stream()
                        .map(complaintMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ComplaintResponse>> getAllComplaints() {

        List<ComplaintResponse> responses =
                complaintService.getAllComplaints()
                        .stream()
                        .map(complaintMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{complaintId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<ComplaintResponse> getComplaintById(
            @PathVariable Long complaintId,
            Authentication authentication) {

        Complaint complaint = complaintService.getComplaintById(
                complaintId, authentication.getName());

        return ResponseEntity.ok(
                complaintMapper.toResponse(complaint));
    }
}