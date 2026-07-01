package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.faculty.types.DegreeType;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ProgramDTOResponse {
    private String name;
    private Integer duration;
    private DegreeType degreeType;
    private DepartmentDTOResponse department;
}
