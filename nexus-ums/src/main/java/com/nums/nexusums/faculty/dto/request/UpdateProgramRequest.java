package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.DegreeType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record UpdateProgramRequest(

        @Size(min = 2, max = 100, message = "Program name must be between 2 and 100 characters")
        String name,

        DegreeType degree,

        UUID departmentId

) {
}