package com.nums.nexusums.faculty.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProgramStatsResponse {
    private long totalStudents;
    private long totalCreditsUnits;
    private long totalCourses;
}
