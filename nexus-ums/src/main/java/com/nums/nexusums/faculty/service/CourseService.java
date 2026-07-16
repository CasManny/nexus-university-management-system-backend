package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.*;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CourseService {
    ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request);
    ApiResponse<CourseDTOResponse> updateCourse(UUID courseId, UpdateCourseRequest request);
    void deactivateCourse(UUID courseId);
    ApiResponse<CourseDTOResponse> getCourseById(UUID courseId);
    ApiPaginatedResponse<CourseDTOResponse> getAllCourse(CourseFilterCriteria criteria, Pageable pageable);
    ApiResponse<CourseDTOResponse> assignCourseToProgram(AssignCourseToProgramRequest request);
    ApiResponse<String> assignCourseToLecture(AssignCourseRequest request);
}
