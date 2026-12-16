package com.example.complaint_management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.complaint_management.dto.StaffRequest;
import com.example.complaint_management.dto.StaffResponse;
import com.example.complaint_management.entity.Staff;
import com.example.complaint_management.entity.User;
import com.example.complaint_management.enums.Role;
import com.example.complaint_management.repository.StaffRepository;
import com.example.complaint_management.repository.UserRepository;

@Service
public class StaffService {

    private final StaffRepository staffRepository;
    private final UserRepository userRepository;

    public StaffService(StaffRepository staffRepository,
                        UserRepository userRepository) {
        this.staffRepository = staffRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public StaffResponse createStaff(StaffRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() == Role.ADMIN) {
            throw new IllegalArgumentException(
                    "An admin account cannot be converted into staff"
            );
        }

        if (staffRepository.findByUser(user).isPresent()) {
            throw new IllegalArgumentException(
                    "Staff profile already exists for this user"
            );
        }

        user.setRole(Role.STAFF);
        userRepository.save(user);

        Staff staff = new Staff();
        staff.setUser(user);
        staff.setDepartment(request.getDepartment());
        staff.setDesignation(request.getDesignation());

        Staff savedStaff = staffRepository.save(staff);

        return convertToResponse(savedStaff);
    }

    @Transactional(readOnly = true)
    public List<StaffResponse> getAllStaff() {

        return staffRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private StaffResponse convertToResponse(Staff staff) {

        User user = staff.getUser();

        return new StaffResponse(
                staff.getId(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                staff.getDepartment(),
                staff.getDesignation()
        );
    }
}