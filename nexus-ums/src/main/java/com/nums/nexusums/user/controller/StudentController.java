package com.nums.nexusums.user.controller;

import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.RegisterCourseRequest;
import com.nums.nexusums.user.dto.request.StudentViewCourseCriteria;
import com.nums.nexusums.user.dto.response.StudentResponse;
import com.nums.nexusums.user.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
@Tag(name = "Student management endpoints")
public class StudentController {
    private final StudentService studentService;

    @GetMapping()
    @Operation(summary = "Get student Profile")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentProfile() {
        return ResponseEntity.ok(studentService.getStudentProfile());
    }


    @Operation(summary = "Register for a course")
    @PostMapping("/courses/register")
    public ResponseEntity<ApiResponse<?>> registerCourse(@Valid @RequestBody RegisterCourseRequest request) {
        return ResponseEntity.ok(studentService.registerCourse(request));
    }


    @GetMapping("/courses")
    @Operation(summary = "Get all courses for a program")
    public ResponseEntity<ApiPaginatedResponse<CourseSummary>> viewCoursesInProgram(StudentViewCourseCriteria criteria, @PageableDefault(size = 20, page = 0)Pageable pageable) {
        return ResponseEntity.ok(studentService.viewAllCoursesInAProgram(criteria, pageable));
    }
}
