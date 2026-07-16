package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;

public record AssignedCourseSearchCriteria(
        SemesterType semester,
        String year
) {
}
