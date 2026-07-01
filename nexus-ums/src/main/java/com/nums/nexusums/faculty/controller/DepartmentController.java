package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.service.DepartmentService;
import com.nums.nexusums.shared.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/departments")
@Tag(name = "Department Management", description = "Endpoints for managing departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    @Operation(summary = "Create a new department", description = "Creates a new department with the provided details.")
    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentDTOResponse>> createDepartment(
            @Valid @RequestBody CreateDepartmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(request));
    }

    @Operation(summary = "Update an existing department", description = "Updates the department identified by the given ID.")
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentDTOResponse>> updateDepartment(
            @Valid @RequestBody UpdateDepartmentRequest request,
            @PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, request));
    }

    @Operation(summary = "Delete a department", description = "Deletes the department identified by the given ID. Only administrators can perform this action.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable("id") UUID id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}
