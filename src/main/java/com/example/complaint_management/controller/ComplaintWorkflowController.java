package com.example.complaint_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.complaint_management.dto.ComplaintHistoryResponse;
import com.example.complaint_management.dto.ComplaintResponse;
import com.example.complaint_management.dto.StatusUpdateRequest;
import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.service.ComplaintHistoryMapper;
import com.example.complaint_management.service.ComplaintMapper;
import com.example.complaint_management.service.ComplaintWorkflowService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/workflow")
public class ComplaintWorkflowController {

    private final ComplaintWorkflowService workflowService;
    private final ComplaintMapper complaintMapper;
    private final ComplaintHistoryMapper historyMapper;

    public ComplaintWorkflowController(
            ComplaintWorkflowService workflowService,
            ComplaintMapper complaintMapper,
            ComplaintHistoryMapper historyMapper) {

        this.workflowService = workflowService;
        this.complaintMapper = complaintMapper;
        this.historyMapper = historyMapper;
    }

    @PutMapping("/status/{complaintId}")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<ComplaintResponse> updateComplaintStatus(
            @PathVariable Long complaintId,
            @Valid @RequestBody StatusUpdateRequest request,
            Authentication authentication) {

        Complaint complaint = workflowService.updateComplaintStatus(
                complaintId,
                authentication.getName(),
                request
        );

        return ResponseEntity.ok(
                complaintMapper.toResponse(complaint));
    }

    @GetMapping("/history/{complaintId}")
    @PreAuthorize("hasAnyRole('USER', 'STAFF', 'ADMIN')")
    public ResponseEntity<List<ComplaintHistoryResponse>> getComplaintHistory(
            @PathVariable Long complaintId,
            Authentication authentication) {

        List<ComplaintHistoryResponse> responses =
                workflowService.getComplaintHistory(
                        complaintId,
                        authentication.getName())
                        .stream()
                        .map(historyMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(responses);
    }
}