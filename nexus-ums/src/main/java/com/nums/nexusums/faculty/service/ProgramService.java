package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateProgramRequest;
import com.nums.nexusums.faculty.dto.request.UpdateProgramRequest;
import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.shared.ApiResponse;

import java.util.UUID;

public interface ProgramService {
    ApiResponse<ProgramDTOResponse> createDepartment(CreateProgramRequest request);
    ApiResponse<ProgramDTOResponse> updateDepartment(UUID programId,UpdateProgramRequest request);
    void deleteDepartment(UUID departmentId);
}
