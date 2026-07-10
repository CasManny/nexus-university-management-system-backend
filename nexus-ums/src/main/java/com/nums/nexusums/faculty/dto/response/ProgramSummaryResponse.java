package com.nums.nexusums.faculty.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ProgramSummaryResponse {
    private UUID programId;
    private String name;
}
