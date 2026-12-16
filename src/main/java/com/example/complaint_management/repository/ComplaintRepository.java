package com.example.complaint_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.entity.User;
import com.example.complaint_management.enums.ComplaintStatus;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByUser(User user);

    List<Complaint> findByStatus(ComplaintStatus status);
}