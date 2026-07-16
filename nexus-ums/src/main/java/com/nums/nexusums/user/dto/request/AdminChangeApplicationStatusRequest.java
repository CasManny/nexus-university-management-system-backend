package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.user.types.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

public record AdminChangeApplicationStatusRequest(
        @NotNull(message = "Application status is required")
        ApplicationStatus status
) {
}
