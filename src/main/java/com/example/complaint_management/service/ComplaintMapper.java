package com.example.complaint_management.service;

import org.springframework.stereotype.Component;

import com.example.complaint_management.dto.ComplaintResponse;
import com.example.complaint_management.entity.Complaint;

@Component
public class ComplaintMapper {

    public ComplaintResponse toResponse(Complaint complaint) {

        ComplaintResponse response = new ComplaintResponse();

        response.setId(complaint.getId());
        response.setTitle(complaint.getTitle());
        response.setDescription(complaint.getDescription());
        response.setCategory(complaint.getCategory());
        response.setStatus(complaint.getStatus());
        response.setPriority(complaint.getPriority());
        response.setCreatedAt(complaint.getCreatedAt());
        response.setUpdatedAt(complaint.getUpdatedAt());

        response.setUserId(complaint.getUser().getId());
        response.setUserName(complaint.getUser().getName());

        return response;
    }
}