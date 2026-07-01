package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.request.EditFacultyRequest;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.shared.ApiResponse;

import java.util.UUID;

public interface FacultyService {
    ApiResponse<FacultyDTOResponse> addFaculty(CreateFacultyRequest request);
    ApiResponse<FacultyDTOResponse> editFacultyDetails(UUID facultyId, EditFacultyRequest request);
    void deleteFaculty(UUID facultyId);
}
