package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;

public record SearchFacultyRequest(
        @NotBlank(message = "Search term is required")
        String search
) {
}
