package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateDepartmentRequest(
        @NotBlank(message = "Department name is required")
        @Size(min = 3, max = 150, message = "Department name must be between 3 and 150 characters")
        String name,

        @NotBlank(message = "Department code is required")
        @Size(min = 2, max = 10, message = "Department code must be between 2 and 10 characters")
        String code,

        @NotNull(message = "Faculty ID is required")
        UUID facultyId
) {
}
