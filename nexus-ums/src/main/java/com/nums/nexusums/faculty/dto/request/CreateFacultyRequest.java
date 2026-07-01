package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateFacultyRequest(
        @NotBlank(message = "Name of faculty is required")
        @Size(min = 5, max = 100, message = "Name should be between 5 to 100 characters")
        String name
) {
}
