package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.DegreeType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateProgramRequest(

        @NotBlank(message = "Program name is required")
        String name,

        @NotNull(message = "Program duration is required")
        @Min(value = 1, message = "Program duration must be at least 1 year")
        @Max(value = 10, message = "Program duration cannot exceed 10 years")
        Integer duration,

        @NotNull(message = "Degree type is required")
        DegreeType degree,

        @NotNull(message = "Department ID is required")
        UUID departmentId

) {
}