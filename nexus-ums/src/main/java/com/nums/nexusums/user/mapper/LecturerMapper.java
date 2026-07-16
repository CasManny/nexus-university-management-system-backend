package com.nums.nexusums.user.mapper;

import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.user.model.Lecturer;

public class LecturerMapper {

    public static LecturerDTOResponse toResponse(Lecturer dean) {
        return LecturerDTOResponse.builder()
                .id(dean.getId())
                .staffId(dean.getStaffId())
                .designation(dean.getDesignation().getDisplayName())
                .fullName(dean.getUser().getFullName())
                .departmentName(dean.getAssignedDepartment().getName())
                .build();
    }
}
