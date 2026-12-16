package com.example.complaint_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.complaint_management.dto.AssignComplaintRequest;
import com.example.complaint_management.entity.Assignment;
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

import jakarta.transaction.Transactional;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final ComplaintRepository complaintRepository;
    private final StaffRepository staffRepository;
    private final UserRepository userRepository;
    private final ComplaintHistoryRepository historyRepository;

    public AssignmentService(
            AssignmentRepository assignmentRepository,
            ComplaintRepository complaintRepository,
            StaffRepository staffRepository,
            UserRepository userRepository,
            ComplaintHistoryRepository historyRepository) {

        this.assignmentRepository = assignmentRepository;
        this.complaintRepository = complaintRepository;
        this.staffRepository = staffRepository;
        this.userRepository = userRepository;
        this.historyRepository = historyRepository;
    }

    // Assign complaint to staff
    @Transactional
    public Assignment assignComplaint(
            Long complaintId,
            String adminEmail,
            AssignComplaintRequest request) {

        User admin = userRepository.findByEmail(adminEmail)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        if (admin.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only admin can assign complaints");
        }

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        Staff staff = staffRepository.findById(request.getStaffId())
                .orElseThrow(() -> new RuntimeException("Staff not found"));

        ComplaintStatus previousStatus = complaint.getStatus();

        Assignment assignment = new Assignment();

        assignment.setComplaint(complaint);
        assignment.setStaff(staff);
        assignment.setAssignedBy(admin);
        assignment.setRemarks(request.getRemarks());

        complaint.setStatus(ComplaintStatus.ASSIGNED);

        complaintRepository.save(complaint);

        Assignment savedAssignment = assignmentRepository.save(assignment);

        // Record assignment history
        ComplaintHistory history = new ComplaintHistory();

        history.setComplaint(complaint);
        history.setUpdatedBy(admin);
        history.setPreviousStatus(previousStatus);
        history.setNewStatus(ComplaintStatus.ASSIGNED);
        history.setRemarks(
                request.getRemarks() != null
                        ? request.getRemarks()
                        : "Complaint assigned to staff"
        );

        historyRepository.save(history);

        return savedAssignment;
    }

    // Get staff assignments
    @Transactional
    public List<Assignment> getStaffAssignments(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.STAFF) {
            throw new RuntimeException("Only staff can view assignments");
        }

        Staff staff = staffRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Staff profile not found"));

        return assignmentRepository
                .findAssignmentsWithDetailsByStaffId(staff.getId());
    }
}