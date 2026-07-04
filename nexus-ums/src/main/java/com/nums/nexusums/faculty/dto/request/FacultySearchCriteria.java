package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.shared.StatusType;

public record FacultySearchCriteria(
        String name,
        StatusType status
) {
}
