package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;

import java.util.UUID;

public record CreateCourseRequest(
        String code,
        String title,
        SemesterType semester,
        double unit,
        Level level,
        UUID programId,
        UUID lecturerId
) {
}
