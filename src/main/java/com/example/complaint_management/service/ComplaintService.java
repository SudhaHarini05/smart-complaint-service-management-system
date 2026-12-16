package com.example.complaint_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.complaint_management.dto.ComplaintRequest;
import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.entity.ComplaintHistory;
import com.example.complaint_management.entity.User;
import com.example.complaint_management.enums.ComplaintStatus;
import com.example.complaint_management.enums.Role;
import com.example.complaint_management.repository.ComplaintHistoryRepository;
import com.example.complaint_management.repository.ComplaintRepository;
import com.example.complaint_management.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final UserRepository userRepository;
    private final ComplaintHistoryRepository historyRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            UserRepository userRepository,
            ComplaintHistoryRepository historyRepository) {

        this.complaintRepository = complaintRepository;
        this.userRepository = userRepository;
        this.historyRepository = historyRepository;
    }

    // Submit complaint
    @Transactional
    public Complaint submitComplaint(String email, ComplaintRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Complaint complaint = new Complaint();

        complaint.setTitle(request.getTitle());
        complaint.setDescription(request.getDescription());
        complaint.setCategory(request.getCategory());
        complaint.setPriority(request.getPriority());
        complaint.setStatus(ComplaintStatus.SUBMITTED);
        complaint.setUser(user);

        Complaint savedComplaint = complaintRepository.save(complaint);

        // Record initial complaint history
        ComplaintHistory history = new ComplaintHistory();

        history.setComplaint(savedComplaint);
        history.setUpdatedBy(user);
        history.setPreviousStatus(null);
        history.setNewStatus(ComplaintStatus.SUBMITTED);
        history.setRemarks("Complaint submitted");

        historyRepository.save(history);

        return savedComplaint;
    }

    // Get user's complaints
    public List<Complaint> getUserComplaints(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return complaintRepository.findByUser(user);
    }

    // Get all complaints
    public List<Complaint> getAllComplaints() {

        return complaintRepository.findAll();
    }

    // Get complaint by ID
    public Complaint getComplaintById(Long complaintId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Complaint complaint = complaintRepository.findById(complaintId)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        if (!complaint.getUser().getId().equals(user.getId())
                && user.getRole() != Role.ADMIN) {

            throw new RuntimeException("You are not authorized to view this complaint");
        }

        return complaint;
    }
}