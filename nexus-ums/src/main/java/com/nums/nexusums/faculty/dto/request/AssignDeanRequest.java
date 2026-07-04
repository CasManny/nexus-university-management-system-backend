package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record AssignDeanRequest(
        @NotBlank(message = "Lecturer Id is required")
        UUID deanId
) {
}
