package com.nums.nexusums.user.service;

import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.*;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.dto.response.ApplicationDetails;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AdministratorService {
    ApiResponse<String> registerCourseForStudent(AdminRegisterCourseRequest request);
    ApiPaginatedResponse<StudentSummaryResponse> searchForStudent(AdminSearchStudentCriteria criteria, Pageable pageable);
    ApiResponse<String> graduateAStudent(UUID studentId);
    ApiPaginatedResponse<ApplicationDTOResponse> viewAllApplications(AdminSearchApplicationCriteria criteria, Pageable pageable);
    ApiResponse<ApplicationDetails> viewApplicationById(UUID applicationId);
    ApiResponse<String> approveApplication(UUID applicationId);
    ApiResponse<String> changeApplicationStatus(UUID applicationId, AdminChangeApplicationStatusRequest request);
    ApiResponse<String> registerALecturer(AdminRegisterLecturerRequest request);
}
