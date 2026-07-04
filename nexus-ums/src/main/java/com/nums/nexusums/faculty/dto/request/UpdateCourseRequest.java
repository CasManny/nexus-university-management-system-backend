package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record UpdateCourseRequest(
        String code,

        String title,

        SemesterType semester,

        @Positive(message = "Course unit must be greater than zero")
        Double unit,

        Level level,

        UUID programId
) {
}
