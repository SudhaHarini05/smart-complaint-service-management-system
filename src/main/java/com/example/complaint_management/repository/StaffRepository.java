package com.example.complaint_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.complaint_management.entity.Staff;
import com.example.complaint_management.entity.User;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    Optional<Staff> findByUser(User user);
}