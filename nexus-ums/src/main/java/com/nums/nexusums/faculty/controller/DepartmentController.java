package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramSummaryResponse;
import com.nums.nexusums.faculty.service.DepartmentService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentResponse;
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

    @Operation(summary = "Deactivate a department", description = "Deletes the department identified by the given ID. Only administrators can perform this action.")
    @DeleteMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateDepartment(@PathVariable("id") UUID id) {
        departmentService.deActivateDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get department By Id", description = "Get a department by id")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentDTOResponse>> getDepartmentById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @Operation(summary = "Get all departments", description = "Get all the departments in the school")
    @GetMapping
    public ResponseEntity<ApiPaginatedResponse<DepartmentDTOResponse>> getAllDepartments(@PageableDefault(sort = "name", size = 10, page = 0) Pageable pageable)  {
        return ResponseEntity.ok(departmentService.getAllDepartments(pageable));
    }

    @Operation(summary = "Activate a department")
    @GetMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<DepartmentDTOResponse>> activateDepartment(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.activateDepartment(id));
    }

    @Operation(summary = "Get all programs for a department")
    @GetMapping("/{id}/departments")
    public ResponseEntity<ApiPaginatedResponse<ProgramSummaryResponse>> getAllDepartmentsProgram(
            @Parameter(name = "id", description = "Provide a department Id")
            @PathVariable("id") UUID id, @PageableDefault(sort = "name", size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok(departmentService.getAllDepartmentPrograms(id, pageable));
    }

    @Operation(summary = "Get all programs offered by a department")
    @GetMapping("/{id}/lecturers")
    public ResponseEntity<ApiPaginatedResponse<LecturerDTOResponse>> getDepartmentLectures(@PageableDefault(sort = "name", size = 10, page = 0) Pageable pageable, @PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.getDepartmentLecturers(id, pageable));
    }

    @Operation(summary = "Get students by departments")
    @GetMapping("/{id}/students")
    public ResponseEntity<ApiPaginatedResponse<StudentResponse>> getDepartmentStudents(@PageableDefault(sort = "name", size = 10, page = 0) Pageable pageable, @PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.getDepartmentStudents(id, pageable));
    }

    @Operation(summary = "Assign a lecturer to a department")
    @PostMapping("/{id}/assign-lecturer")
    public ResponseEntity<ApiResponse<String>> assignLectureToDept(@PathVariable("id") UUID id, @RequestParam("lecturerId") UUID lecturerId) {
        return ResponseEntity.ok(departmentService.assignLecturerToDepartment(id, lecturerId));
    }

    @Operation(summary = "Assign HOD to a department")
    @PostMapping("/{id}/assign-hod")
    public ResponseEntity<ApiResponse<String>> assignDeptHod(@PathVariable("id") UUID id, @RequestParam("lecturerId") UUID lecturerId) {
        return ResponseEntity.ok(departmentService.assignDeptHod(id, lecturerId));
    }


    @Operation(summary = "Get department HOD")
    @PatchMapping("/{id}/hod")
    public ResponseEntity<ApiResponse<LecturerDTOResponse>> getDepartmentHod(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.getDepartmentHod(id));
    }

    @Operation(summary = "Get department HOD")
    @DeleteMapping("/{id}/remove-lecturer")
    public ResponseEntity<ApiResponse<String>> removeLecturerFromDept(@PathVariable("id") UUID id, @RequestParam("lecturerId") UUID lecturerId ) {
        return ResponseEntity.ok(departmentService.removeLecturerFromDept(id, lecturerId));
    }

    @Operation(summary = "Remove Department HOD")
    @DeleteMapping("/{id}/remove-hod")
    public ResponseEntity<ApiResponse<String>> removeDepartmentHod(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(departmentService.removeDepartmentHod(id));
    }




}
