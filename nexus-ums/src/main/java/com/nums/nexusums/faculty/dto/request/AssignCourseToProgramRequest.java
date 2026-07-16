package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record AssignCourseToProgramRequest(
        @NotBlank(message = "Course Id is required")
        UUID courseId,

        @NotBlank(message = "program Id is required")
        UUID programId
) {
}
