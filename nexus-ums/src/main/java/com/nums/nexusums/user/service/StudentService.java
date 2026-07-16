package com.nums.nexusums.user.service;

import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.RegisterCourseRequest;
import com.nums.nexusums.user.dto.request.StudentViewCourseCriteria;
import com.nums.nexusums.user.dto.request.UpdateProfileRequest;
import com.nums.nexusums.user.dto.response.StudentResponse;
import org.springframework.data.domain.Pageable;

public interface StudentService {
    ApiResponse<StudentResponse> getStudentProfile();
    ApiResponse<?> updateProfile(UpdateProfileRequest request);
    ApiPaginatedResponse<CourseSummary> viewAllCoursesInAProgram(StudentViewCourseCriteria criteria, Pageable pageable);
    ApiResponse<String> registerCourse(RegisterCourseRequest request);
}
