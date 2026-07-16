package com.nums.nexusums.faculty.dto.response;

import com.nums.nexusums.faculty.types.GradeType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class CourseEnrollmentResponse {
    private Double score;
    private GradeType grade;
    private String courseCode;
    private String courseTitle;
    private UUID studentId;
    private String studentName;
    private String academicYear;
}
