package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.user.types.ApplicationStatus;

import java.time.LocalDate;
import java.util.UUID;

public record AdminSearchApplicationCriteria(
        LocalDate startDate,
        LocalDate endDate,
        UUID programId,
        ApplicationStatus status
) {
}
