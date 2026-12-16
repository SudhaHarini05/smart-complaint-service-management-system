package com.example.complaint_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.entity.ComplaintHistory;

public interface ComplaintHistoryRepository extends JpaRepository<ComplaintHistory, Long> {

    List<ComplaintHistory> findByComplaintOrderByChangedAtAsc(Complaint complaint);
}