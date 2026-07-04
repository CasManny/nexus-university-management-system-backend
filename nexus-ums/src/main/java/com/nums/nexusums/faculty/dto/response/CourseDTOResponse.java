package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.shared.Level;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseDTOResponse {
    private String code;
    private String title;
    private String semester;
    private double unit;
    private Level level;
    private ProgramDTOResponse program;
}
