package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;

public record StudentViewCourseCriteria(
        String code,
        SemesterType semester,
        Level level,
        String title
) {
}
