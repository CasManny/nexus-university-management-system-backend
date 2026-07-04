package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.request.EditFacultyRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentSummaryResponse;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.dto.response.FacultyStatsResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface FacultyService {
    ApiResponse<FacultyDTOResponse> addFaculty(CreateFacultyRequest request);
    ApiResponse<FacultyDTOResponse> editFacultyDetails(UUID facultyId, EditFacultyRequest request);
    void deactivateFaculty(UUID facultyId);
    void archiveFaculty(UUID facultyId);
    ApiPaginatedResponse<FacultyDTOResponse> getAllFaculties(Pageable pageable);
    ApiResponse<FacultyDTOResponse> getFacultyById(UUID facultyId);
    ApiPaginatedResponse<DepartmentSummaryResponse> getFaultyDepartments(UUID facultyId, Pageable pageable);
    ApiPaginatedResponse<LecturerDTOResponse> getFaultyLecturers(UUID facultyId, Pageable pageable);
    ApiPaginatedResponse<StudentSummaryResponse> getFacultyStudents(UUID facultyId, Pageable pageable);
    ApiResponse<FacultyDTOResponse> assignFacultyDean(UUID facultyId, UUID deanId);
    ApiResponse<FacultyDTOResponse> removeFacultyDean(UUID facultyId, UUID deanId);
    ApiResponse<FacultyStatsResponse> getFacultyStats(UUID facultyId);
    ApiPaginatedResponse<FacultyDTOResponse> searchFaculty(String keyword, Pageable pageable);
}
