package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.faculty.dto.request.CreateCourseRequest;
import com.nums.nexusums.faculty.dto.request.UpdateCourseRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.service.CourseService;
import com.nums.nexusums.shared.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CourseServiceImpl implements CourseService {
    @Override
    public ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request) {
        return null;
    }

    @Override
    public ApiResponse<CourseDTOResponse> updateCourse(UpdateCourseRequest request) {
        return null;
    }

    @Override
    public void deleteCourse(UUID courseId) {

    }
}
