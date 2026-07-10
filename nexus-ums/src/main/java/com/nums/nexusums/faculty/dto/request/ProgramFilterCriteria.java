package com.nums.nexusums.faculty.dto.request;

import com.nums.nexusums.faculty.types.DegreeType;
import com.nums.nexusums.shared.StatusType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

public record ProgramFilterCriteria (
        String name,
        StatusType status,
        DegreeType degree,
        UUID departmentId
) {

}
