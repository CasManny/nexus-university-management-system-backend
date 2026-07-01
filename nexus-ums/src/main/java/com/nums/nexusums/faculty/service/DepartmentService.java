package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.shared.ApiResponse;

import java.util.UUID;

public interface DepartmentService {
    ApiResponse<DepartmentDTOResponse> createDepartment(CreateDepartmentRequest request);
    ApiResponse<DepartmentDTOResponse> updateDepartment(UUID id, UpdateDepartmentRequest request);
    void deleteDepartment(UUID departmentId);
}
