package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;

import java.util.UUID;

public record CourseFilterCriteria(
        String code,
        String title,
        SemesterType semester,
        Level level,
        UUID programId
) {
}
