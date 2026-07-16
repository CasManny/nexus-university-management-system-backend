package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.*;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.service.CourseService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/courses")
@Tag(
        name = "Course Management",
        description = "Endpoints for creating, updating, and deleting university courses."
)
public class CourseController {

    private final CourseService courseService;

    @Operation(
            summary = "Create a new course",
            description = "Creates a new course under a department."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<CourseDTOResponse>> createCourse(
            @Valid @RequestBody CreateCourseRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(courseService.createCourse(request));
    }

    @Operation(
            summary = "Update a course",
            description = "Updates an existing course using its unique identifier."
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseDTOResponse>> updateCourse(
            @Parameter(
                    description = "Unique identifier of the course",
                    required = true,
                    example = "d290f1ee-6c54-4b01-90e6-d701748f0851"
            )
            @PathVariable("id") UUID courseId,
            @Valid @RequestBody UpdateCourseRequest request
    ) {
        return ResponseEntity.ok(courseService.updateCourse(courseId, request));
    }

    @Operation(
            summary = "Delete a course",
            description = "Deletes a course by its unique identifier."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @Parameter(
                    description = "Unique identifier of the course",
                    required = true,
                    example = "d290f1ee-6c54-4b01-90e6-d701748f0851"
            )
            @PathVariable("id") UUID courseId
    ) {
        courseService.deactivateCourse(courseId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get course by id")
    public ResponseEntity<ApiResponse<CourseDTOResponse>> getCourseById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }


    @GetMapping()
    @Operation(summary = "Get all courses")
    public ResponseEntity<ApiPaginatedResponse<CourseDTOResponse>> getAllCourses(CourseFilterCriteria criteria, @PageableDefault(page = 0, size = 20)Pageable pageable) {
        return ResponseEntity.ok(courseService.getAllCourse(criteria, pageable));
    }

    @PostMapping("/assign/program")
    @Operation(summary = "Assign course to program")
    public ResponseEntity<ApiResponse<CourseDTOResponse>> assignCourseToProgram(@Valid @RequestBody AssignCourseToProgramRequest request) {
        return ResponseEntity.ok(courseService.assignCourseToProgram(request));
    }

    @PostMapping("/assign/lecturer")
    @Operation(summary = "Assign course to a lecturer")
    public ResponseEntity<ApiResponse<?>> assignCourseToLecturer(@Valid @RequestBody AssignCourseRequest request) {
        return ResponseEntity.ok(courseService.assignCourseToLecture(request));
    }
}