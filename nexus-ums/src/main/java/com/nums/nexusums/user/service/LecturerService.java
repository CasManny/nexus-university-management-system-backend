package com.nums.nexusums.user.service;

import com.nums.nexusums.faculty.dto.response.CourseEnrollmentResponse;
import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.AssignedCourseSearchCriteria;
import com.nums.nexusums.user.dto.request.ViewStudentOfferedCourseCriteria;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LecturerService {
    ApiResponse<LecturerDTOResponse> getLecturerProfile();
    ApiResponse<List<CourseSummary>> viewAssignedCourses(AssignedCourseSearchCriteria criteria);
    ApiPaginatedResponse<CourseEnrollmentResponse> viewStudentsOfferingCourse(ViewStudentOfferedCourseCriteria criteria, Pageable pageable);

}
