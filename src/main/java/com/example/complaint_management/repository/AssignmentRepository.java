package com.example.complaint_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.complaint_management.entity.Assignment;
import com.example.complaint_management.entity.Complaint;
import com.example.complaint_management.entity.Staff;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByStaff(Staff staff);

    List<Assignment> findByComplaint(Complaint complaint);

    @Query("""
        SELECT a FROM Assignment a
        JOIN FETCH a.complaint c
        JOIN FETCH a.staff s
        JOIN FETCH s.user
        JOIN FETCH a.assignedBy
        WHERE s.id = :staffId
    """)
    List<Assignment> findAssignmentsWithDetailsByStaffId(
            @Param("staffId") Long staffId);
}