package com.example.complaint_management.service;

import org.springframework.stereotype.Component;

import com.example.complaint_management.dto.ComplaintHistoryResponse;
import com.example.complaint_management.entity.ComplaintHistory;

@Component
public class ComplaintHistoryMapper {

    public ComplaintHistoryResponse toResponse(
            ComplaintHistory history) {

        ComplaintHistoryResponse response =
                new ComplaintHistoryResponse();

        response.setId(history.getId());

        response.setComplaintId(
                history.getComplaint().getId());

        response.setPreviousStatus(
                history.getPreviousStatus());

        response.setNewStatus(
                history.getNewStatus());

        response.setUpdatedBy(
                history.getUpdatedBy().getName());

        response.setRemarks(history.getRemarks());
        response.setChangedAt(history.getChangedAt());

        return response;
    }
}