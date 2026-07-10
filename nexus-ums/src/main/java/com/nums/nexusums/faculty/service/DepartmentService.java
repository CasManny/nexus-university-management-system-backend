package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramSummaryResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface DepartmentService {
    ApiResponse<DepartmentDTOResponse> createDepartment(CreateDepartmentRequest request);
    ApiResponse<DepartmentDTOResponse> updateDepartment(UUID id, UpdateDepartmentRequest request);
    void deActivateDepartment(UUID departmentId);
    ApiResponse<DepartmentDTOResponse> getDepartmentById(UUID id);
    ApiPaginatedResponse<DepartmentDTOResponse> getAllDepartments(Pageable pageable);
    ApiResponse<DepartmentDTOResponse> activateDepartment(UUID deptId);
    ApiPaginatedResponse<ProgramSummaryResponse> getAllDepartmentPrograms(UUID deptId, Pageable pageable);
    ApiPaginatedResponse<LecturerDTOResponse> getDepartmentLecturers(UUID deptId, Pageable pageable);
    ApiPaginatedResponse<StudentResponse> getDepartmentStudents(UUID deptId, Pageable pageable);
    ApiResponse<String> assignLecturerToDepartment(UUID deptId, UUID lecturerId);
    ApiResponse<String> assignDeptHod(UUID deptId, UUID lecturerId);
    ApiResponse<String> removeLecturerFromDept(UUID deptId, UUID lecturerId);
    ApiResponse<LecturerDTOResponse> getDepartmentHod(UUID deptId);
    ApiResponse<String> removeDepartmentHod(UUID deptId);
}
