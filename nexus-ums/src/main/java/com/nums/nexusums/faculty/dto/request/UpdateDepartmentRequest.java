package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateDepartmentRequest(
        @Size(min = 3, max = 150, message = "Department name must be between 3 and 150 characters")
        String name,

        @Size(min = 2, max = 10, message = "Department code must be between 2 and 10 characters")
        String code,

        UUID facultyId,
        UUID hodId
) {
}
