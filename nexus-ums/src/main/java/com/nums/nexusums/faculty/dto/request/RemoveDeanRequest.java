package com.nums.nexusums.faculty.dto.request;

import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record RemoveDeanRequest(
        @NotBlank(message = "Lecturer Id is required")
        UUID lecturerId
) {
}
