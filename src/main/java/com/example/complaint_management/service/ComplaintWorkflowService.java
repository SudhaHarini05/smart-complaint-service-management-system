package com.example.complaint_management.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.complaint_management.dto.StatusUpdateRequest;
import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.entity.ComplaintHistory;
import com.example.complaint_management.entity.Staff;
import com.example.complaint_management.entity.User;
import com.example.complaint_management.enums.ComplaintStatus;
import com.example.complaint_management.enums.Role;
import com.example.complaint_management.repository.AssignmentRepository;
import com.example.complaint_management.repository.ComplaintHistoryRepository;
import com.example.complaint_management.repository.ComplaintRepository;
import com.example.complaint_management.repository.StaffRepository;
import com.example.complaint_management.repository.UserRepository;

@Service
public class ComplaintWorkflowService {

    private final ComplaintRepository complaintRepository;
    private final ComplaintHistoryRepository historyRepository;
    private final UserRepository userRepository;
    private final StaffRepository staffRepository;
    private final AssignmentRepository assignmentRepository;

    public ComplaintWorkflowService(
            ComplaintRepository complaintRepository,
            ComplaintHistoryRepository historyRepository,
            UserRepository userRepository,
            StaffRepository staffRepository,
            AssignmentRepository assignmentRepository) {

        this.complaintRepository = complaintRepository;
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
        this.staffRepository = staffRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public Complaint updateComplaintStatus(
            Long complaintId,
            String email,
            StatusUpdateRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (user.getRole() != Role.STAFF) {
            throw new AccessDeniedException(
                    "Only staff members can update complaint status");
        }

        Staff staff = staffRepository.findByUser(user)
                .orElseThrow(() ->
                        new RuntimeException("Staff profile not found"));

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        boolean assignedToStaff =
                assignmentRepository.findByComplaint(complaint)
                        .stream()
                        .anyMatch(assignment ->
                                assignment.getStaff().getId()
                                        .equals(staff.getId()));

        if (!assignedToStaff) {
            throw new AccessDeniedException(
                    "This complaint is not assigned to you");
        }

        ComplaintStatus newStatus = request.getStatus();

        if (newStatus != ComplaintStatus.IN_PROGRESS
                && newStatus != ComplaintStatus.RESOLVED) {

            throw new IllegalArgumentException(
                    "Staff can update status only to IN_PROGRESS or RESOLVED");
        }

        ComplaintStatus previousStatus = complaint.getStatus();

        if (previousStatus == ComplaintStatus.RESOLVED
                || previousStatus == ComplaintStatus.CLOSED
                || previousStatus == ComplaintStatus.REJECTED) {

            throw new IllegalStateException(
                    "This complaint can no longer be updated");
        }

        if (newStatus == ComplaintStatus.RESOLVED
                && previousStatus != ComplaintStatus.IN_PROGRESS) {

            throw new IllegalStateException(
                    "Complaint must be IN_PROGRESS before it can be RESOLVED");
        }

        ComplaintHistory history = new ComplaintHistory();

        history.setComplaint(complaint);
        history.setUpdatedBy(user);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(newStatus);
        history.setRemarks(request.getRemarks());

        historyRepository.save(history);

        complaint.setStatus(newStatus);
        complaint.setUpdatedAt(LocalDateTime.now());

        return complaintRepository.save(complaint);
    }

    @Transactional(readOnly = true)
    public List<ComplaintHistory> getComplaintHistory(
            Long complaintId,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() ->
                        new RuntimeException("Complaint not found"));

        boolean isOwner =
                complaint.getUser().getId().equals(user.getId());

        boolean isAdmin = user.getRole() == Role.ADMIN;

        boolean isAssignedStaff = false;

        if (user.getRole() == Role.STAFF) {

            Staff staff = staffRepository.findByUser(user)
                    .orElseThrow(() ->
                            new RuntimeException("Staff profile not found"));

            isAssignedStaff =
                    assignmentRepository.findByComplaint(complaint)
                            .stream()
                            .anyMatch(assignment ->
                                    assignment.getStaff().getId()
                                            .equals(staff.getId()));
        }

        if (!isOwner && !isAdmin && !isAssignedStaff) {
            throw new AccessDeniedException(
                    "You cannot access this complaint history");
        }

        return historyRepository
                .findByComplaintOrderByChangedAtAsc(complaint);
    }
}