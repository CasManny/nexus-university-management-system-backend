package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.faculty.types.SemesterType;

public record ViewStudentOfferedCourseCriteria(
        String academicYear,
        SemesterType semester,
        String studentName,
        String courseCode
) {
}
