package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.shared.Level;

import java.util.UUID;

public record AdminSearchStudentCriteria(
        String matricNo,
        String academicYear,
        UUID programId,
        Level level,
        int admissionSession
) {
}
