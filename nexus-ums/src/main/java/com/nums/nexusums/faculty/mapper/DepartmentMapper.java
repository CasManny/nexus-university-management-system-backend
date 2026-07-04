package com.nums.nexusums.faculty.mapper;

import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.dto.response.DepartmentSummaryResponse;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.user.mapper.LecturerMapper;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {
    public DepartmentDTOResponse toResponse(Department department) {

        var hod = (department.getHeadOfDepartment() != null)
                ? LecturerMapper.toResponse(department.getHeadOfDepartment())
                : null;

        return DepartmentDTOResponse.builder()
                .name(department.getName())
                .code(department.getCode())
                .id(department.getId())
                .headOfDepartment(hod)
                .build();

    }

    public DepartmentSummaryResponse toDepartmentSummaryWithoutHOD(Department department) {
        return DepartmentSummaryResponse.builder()
                .id(department.getId())
                .code(department.getCode())
                .name(department.getName())
                .build();
    }
}
