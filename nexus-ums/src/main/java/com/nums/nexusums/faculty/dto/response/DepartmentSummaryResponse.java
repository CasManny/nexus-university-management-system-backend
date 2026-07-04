package com.nums.nexusums.faculty.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DepartmentSummaryResponse {
    private UUID id;
    private String name;
    private String code;
}
