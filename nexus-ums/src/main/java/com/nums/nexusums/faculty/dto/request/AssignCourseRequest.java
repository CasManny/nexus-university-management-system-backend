package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AssignCourseRequest(
        @NotNull(message = "Course id is required")
        UUID courseId,

        @NotBlank(message = "Staff id is required")
        String staffId,

        @NotBlank(message = "Academic year is required")
        String academicYear,

        @NotBlank(message = "Semester is required")
        SemesterType semester
) {
}
