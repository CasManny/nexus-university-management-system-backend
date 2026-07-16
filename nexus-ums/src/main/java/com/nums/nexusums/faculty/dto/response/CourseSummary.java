package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.Level;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Builder
@Data
public class CourseSummary {
    private String code;
    private String title;
    private SemesterType semester;
    private Level level;
    private double unit;
    private UUID id;
}
