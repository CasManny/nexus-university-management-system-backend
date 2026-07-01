package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.request.EditFacultyRequest;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.service.FacultyService;
import com.nums.nexusums.shared.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/faculties")
@Tag(
        name = "Faculty Management",
        description = "Endpoints for creating, updating, and deleting university faculties."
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
            summary = "Delete a faculty",
            description = "Deletes a faculty by its unique identifier."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(
            @Parameter(description = "Unique ID of the faculty", required = true)
            @PathVariable("id") UUID facultyId) {

        facultyService.deleteFaculty(facultyId);
        return ResponseEntity.noContent().build();
    }
}