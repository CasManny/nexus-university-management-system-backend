package com.nums.nexusums.faculty.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FacultyStatsResponse {
    private long totalDepartments;
    private long totalStudents;
    private long totalLecturers;
}
