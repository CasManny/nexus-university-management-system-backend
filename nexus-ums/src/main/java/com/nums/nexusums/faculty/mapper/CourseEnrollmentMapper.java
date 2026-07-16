package com.nums.nexusums.faculty.mapper;

import com.nums.nexusums.faculty.dto.response.CourseEnrollmentResponse;
import com.nums.nexusums.faculty.model.EnrolledCourse;
import org.springframework.stereotype.Component;

@Component
public class CourseEnrollmentMapper {
    public CourseEnrollmentResponse toResponse(EnrolledCourse enrolledCourse) {
        return CourseEnrollmentResponse.builder()
                .courseCode(enrolledCourse.getCourse().getCode())
                .grade(enrolledCourse.getGrade())
                .score(enrolledCourse.getScore())
                .courseTitle(enrolledCourse.getCourse().getTitle())
                .studentName(enrolledCourse.getStudent().getUser().getFullName())
                .studentId(enrolledCourse.getStudent().getId())
                .build();
    }
}
