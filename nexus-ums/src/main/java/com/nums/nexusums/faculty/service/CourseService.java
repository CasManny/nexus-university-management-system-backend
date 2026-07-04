package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateCourseRequest;
import com.nums.nexusums.faculty.dto.request.UpdateCourseRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface CourseService {
    ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request);
    ApiResponse<CourseDTOResponse> updateCourse(UUID courseId, UpdateCourseRequest request);
    void deleteCourse(UUID courseId);
    ApiResponse<CourseDTOResponse> getCourseById(UUID courseId);
    ApiPaginatedResponse<Page<CourseDTOResponse>> getAllCourse();
    ApiResponse<CourseDTOResponse> assignCourseToDepartment(UUID courseId, UUID departmentId);
    ApiResponse<CourseDTOResponse> assignCourseToLecture(UUID courseId, UUID lecturerId);
    ApiPaginatedResponse<Page<CourseDTOResponse>> viewStudentsInCourse(UUID courseId);
}
