package com.nums.nexusums.user.controller;

import com.nums.nexusums.faculty.dto.response.CourseEnrollmentResponse;
import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.AssignedCourseSearchCriteria;
import com.nums.nexusums.user.dto.request.ViewStudentOfferedCourseCriteria;
import com.nums.nexusums.user.service.LecturerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/lecturers")
@RequiredArgsConstructor
@RestController
@Tag(name = "Lecturers Management Endpoints")
public class LecturerController {
    private final LecturerService lecturerService;

    @GetMapping("/me")
    @Operation(summary = "Get Lecturer Profile")
    public ResponseEntity<ApiResponse<LecturerDTOResponse>> getLecturerProfile() {
        return ResponseEntity.ok(lecturerService.getLecturerProfile());
    }

    @GetMapping("/me/assigned-courses")
    @Operation(summary = "Get courses assigned to a lecturer")
    public ResponseEntity<ApiResponse<List<CourseSummary>>> viewAssignedCourse(@ModelAttribute AssignedCourseSearchCriteria criteria) {
        return ResponseEntity.ok(lecturerService.viewAssignedCourses(criteria));
    }


    @GetMapping("/me/assigned-courses/students")
    @Operation(summary = "Get students assigned to a lecturer")
    public ResponseEntity<ApiPaginatedResponse<CourseEnrollmentResponse>> viewStudentOfferingCourse(@ModelAttribute ViewStudentOfferedCourseCriteria criteria, @PageableDefault(size = 20, page = 0)Pageable pageable) {
        return ResponseEntity.ok(lecturerService.viewStudentsOfferingCourse(criteria, pageable));
    }
}
