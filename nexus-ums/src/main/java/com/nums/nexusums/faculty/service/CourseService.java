package com.nums.nexusums.faculty.service;

import com.nums.nexusums.faculty.dto.request.CreateCourseRequest;
import com.nums.nexusums.faculty.dto.request.UpdateCourseRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.shared.ApiResponse;

import java.util.UUID;

public interface CourseService {
    ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request);
    ApiResponse<CourseDTOResponse> updateCourse(UpdateCourseRequest request);
    void deleteCourse(UUID courseId);

}
