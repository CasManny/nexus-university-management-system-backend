package com.nums.nexusums.user.dto.request;

import java.util.UUID;

public record AdminRegisterCourseRequest(
        UUID courseId,
        String matricNo,
        String academicYear
) {
}
