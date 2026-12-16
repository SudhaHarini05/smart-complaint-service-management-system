package com.example.complaint_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.complaint_management.dto.StaffRequest;
import com.example.complaint_management.dto.StaffResponse;
import com.example.complaint_management.service.StaffService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public StaffResponse createStaff(
            @Valid @RequestBody StaffRequest request) {

        return staffService.createStaff(request);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<StaffResponse> getAllStaff() {

        return staffService.getAllStaff();
    }
}