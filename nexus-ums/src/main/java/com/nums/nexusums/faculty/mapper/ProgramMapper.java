package com.nums.nexusums.faculty.mapper;

import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramSummaryResponse;
import com.nums.nexusums.faculty.model.Program;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProgramMapper {

    private final DepartmentMapper departmentMapper;

    public ProgramDTOResponse toResponse(Program program) {

        var department = (program.getDepartment() != null)
                ? departmentMapper.toResponse(program.getDepartment())
                : null;

        return ProgramDTOResponse.builder()
                .name(program.getName())
                .duration(program.getDuration())
                .degreeType(program.getDegree().getDegreeLabel())
                .department(department)
                .build();
    }

    public ProgramSummaryResponse toSummary(Program program) {
        return ProgramSummaryResponse.builder()
                .programId(program.getId())
                .name(program.getName())
                .build();

    }
}
