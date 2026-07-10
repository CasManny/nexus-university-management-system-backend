package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateProgramRequest;
import com.nums.nexusums.faculty.dto.request.ProgramFilterCriteria;
import com.nums.nexusums.faculty.dto.request.UpdateProgramRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramStatsResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProgramService {
    ApiResponse<ProgramDTOResponse> createProgram(CreateProgramRequest request);
    ApiResponse<ProgramDTOResponse> updateProgram(UUID programId, UpdateProgramRequest request);
    void deactivateProgram(UUID programId);
    ApiResponse<ProgramDTOResponse> getProgramById(UUID programId);
    ApiPaginatedResponse<ProgramDTOResponse> getAllPrograms(ProgramFilterCriteria criteria, Pageable pageable);
    ApiPaginatedResponse<CourseDTOResponse> getProgramCourse(UUID programId, Pageable pageable);
    ApiPaginatedResponse<StudentResponse> getStudentsEnrolledInProgram(UUID programId, Pageable pageable);
    ApiResponse<ProgramStatsResponse> getProgramStats(UUID programId);

}
