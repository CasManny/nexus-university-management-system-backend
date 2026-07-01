package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.faculty.model.Department;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacultyDTOResponse {
    private UUID id;
    private String name;
    private LecturerDTOResponse dean;
    private Set<DepartmentDTOResponse> departments;
}
