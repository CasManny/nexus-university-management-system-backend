package com.nums.nexusums.user.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ApplicationRequest(
        @NotNull(message = "Programme is required")
        UUID programmeId,

        @NotBlank(message = "JAMB result is required")
        String jambResultUrl,

        @NotBlank(message = "Primary school result is required")
        String primarySchoolResultUrl,

        @NotBlank(message = "Waec result is required")
        String waecResultUrl,

        @NotBlank(message = "Neco result is required")
        String necoResultUrl
) {
}
