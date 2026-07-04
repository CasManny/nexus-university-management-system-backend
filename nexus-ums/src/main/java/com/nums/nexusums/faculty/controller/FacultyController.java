package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.*;
import com.nums.nexusums.faculty.dto.response.DepartmentSummaryResponse;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.dto.response.FacultyStatsResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.service.FacultyService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/faculties")
@Tag(
        name = "Faculty Management",
        description = """
                Endpoints for managing university faculties.
                
                Supports creating, updating, deactivating, archiving,
                assigning/removing faculty deans, retrieving faculty
                information, statistics, departments, lecturers,
                students, and searching faculties.
                """
)
public class FacultyController {
    private final FacultyService facultyService;

    @Operation(
            summary = "Create a faculty",
            description = "Creates a new faculty within the university."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<FacultyDTOResponse>> createFaculty(
            @Valid @RequestBody CreateFacultyRequest request) {

        return ResponseEntity.ok(facultyService.addFaculty(request));
    }

    @Operation(
            summary = "Update a faculty",
            description = "Updates the details of an existing faculty."
    )

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FacultyDTOResponse>> updateFaculty(
            @Parameter(description = "Unique ID of the faculty", required = true)
            @PathVariable("id") UUID facultyId,

            @Valid @RequestBody EditFacultyRequest request) {

        return ResponseEntity.ok(facultyService.editFacultyDetails(facultyId, request));
    }

    @Operation(
            summary = "Deactivate a faculty",
            description = "Marks a faculty as inactive while preserving its records."
    )
    @DeleteMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateFaculty(
            @Parameter(description = "Unique ID of the faculty", required = true)
            @PathVariable("id") UUID facultyId) {

        facultyService.deactivateFaculty(facultyId);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Archive a faculty",
            description = "Archives a faculty while preserving historical data."
    )
    @DeleteMapping("/{id}/archive")
    public ResponseEntity<Void> archiveFaculty(
            @Parameter(description = "Unique ID of the faculty", required = true)
            @PathVariable("id") UUID facultyId) {

        facultyService.archiveFaculty(facultyId);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Retrieve all faculties",
            description = "Returns a paginated list of all faculties."
    )
    @GetMapping
    public ResponseEntity<ApiPaginatedResponse<FacultyDTOResponse>> getAllFaculties(@PageableDefault(sort = "name", page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(facultyService.getAllFaculties(pageable));
    }

    @Operation(
            summary = "Retrieve faculty by ID",
            description = "Returns detailed information about a specific faculty."
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FacultyDTOResponse>> getFacultyById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(facultyService.getFacultyById(id));
    }

    @Operation(
            summary = "Retrieve faculty departments",
            description = "Returns a paginated list of departments belonging to a faculty."
    )
    @GetMapping("/{id}/departments")
    public ResponseEntity<ApiPaginatedResponse<DepartmentSummaryResponse>> getFacultyDepartments(@PathVariable("id") UUID id, @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(facultyService.getFaultyDepartments(id, pageable));
    }

    @Operation(
            summary = "Retrieve faculty lecturers",
            description = "Returns a paginated list of lecturers assigned to a faculty."
    )
    @GetMapping("/{id}/lecturers")
    public ResponseEntity<ApiPaginatedResponse<LecturerDTOResponse>> getFacultyLecturers(@PathVariable("id") UUID id, @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(facultyService.getFaultyLecturers(id, pageable));
    }

    @Operation(
            summary = "Retrieve faculty students",
            description = "Returns a paginated list of students enrolled in a faculty."
    )
    @GetMapping("/{id}/students")
    public ResponseEntity<ApiPaginatedResponse<StudentSummaryResponse>> getFacultyStudents(@PathVariable("id") UUID id, @PageableDefault(size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok(facultyService.getFacultyStudents(id, pageable));
    }


    @Operation(
            summary = "Assign a faculty dean",
            description = "Assigns a lecturer as the dean of a faculty."
    )
    @PostMapping("/{id}/assign-dean")
    public ResponseEntity<ApiResponse<FacultyDTOResponse>> assignDean(@PathVariable("id") UUID id, @Valid @RequestBody AssignDeanRequest request) {
        return ResponseEntity.ok(facultyService.assignFacultyDean(id, request.deanId()));
    }

    @Operation(
            summary = "Remove a faculty dean",
            description = "Removes the current dean from a faculty."
    )
    @PostMapping("/{id}/remove-dean")
    public ResponseEntity<ApiResponse<FacultyDTOResponse>> removeDean(@PathVariable("id") UUID id, @Valid @RequestBody RemoveDeanRequest request) {
        return ResponseEntity.ok(facultyService.removeFacultyDean(id, request.lecturerId()));

    }

    @Operation(
            summary = "Retrieve faculty statistics",
            description = "Returns statistical information for a faculty including departments, lecturers, students and other metrics."
    )
    @GetMapping("/{id}/stats")
    public ResponseEntity<ApiResponse<FacultyStatsResponse>> getFacultyStats(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(facultyService.getFacultyStats(id));
    }

    @Operation(
            summary = "Search faculties",
            description = "Searches faculties using the supplied search criteria."
    )
    @GetMapping("/search")
    public ResponseEntity<ApiPaginatedResponse<FacultyDTOResponse>> searchFaculty(@Valid @RequestBody SearchFacultyRequest request, @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(facultyService.searchFaculty(request.search(), pageable));

    }
}