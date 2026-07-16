package com.nums.nexusums.user.controller;

import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.*;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.dto.response.ApplicationDetails;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import com.nums.nexusums.user.service.AdministratorService;
import com.nums.nexusums.user.types.ApplicationStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/api/v1/administrators")
@RequiredArgsConstructor
@RestController
@Tag(name = "Administrator management")
public class AdministratorController {
    private final AdministratorService administratorService;

    @PostMapping("/students/register-course")
    @Operation(summary = "Register course for a student")
    public ResponseEntity<ApiResponse<?>> registerCourserForStudent(@Valid @RequestBody AdminRegisterCourseRequest request) {
        return ResponseEntity.ok(administratorService.registerCourseForStudent(request));
    }

    @GetMapping("/students")
    @Operation(summary = "Get students")
    public ResponseEntity<ApiPaginatedResponse<StudentSummaryResponse>> searchForStudent(AdminSearchStudentCriteria criteria, @PageableDefault(page = 0, size = 20)Pageable pageable) {
        return ResponseEntity.ok(administratorService.searchForStudent(criteria, pageable));
    }

    @PostMapping("/students/{studentId}/graduate")
    @Operation(summary = "Change student status to graduated")
    public ResponseEntity<ApiResponse<String>> graduateStudent(@PathVariable("studentId") UUID id) {
        return ResponseEntity.ok(administratorService.graduateAStudent(id));
    }

    @GetMapping("/applications")
    @Operation(summary = "View all application to the university")
    public ResponseEntity<ApiPaginatedResponse<ApplicationDTOResponse>> viewAllApplications(AdminSearchApplicationCriteria criteria, @PageableDefault(page = 0, size = 20) Pageable pageable) {
        return ResponseEntity.ok(administratorService.viewAllApplications(criteria, pageable));
    }


    @GetMapping("/applications/{id}")
    @Operation(summary = "View application by reference id")
    public ResponseEntity<ApiResponse<ApplicationDetails>> viewApplicationById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(administratorService.viewApplicationById(id));

    }

    @PostMapping("/applications/{id}")
    @Operation(summary = "Approve application")
    public ResponseEntity<ApiResponse<String>> approveApplication(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(administratorService.approveApplication(id));
    }

    @PostMapping("/application/{id}/change-status")
    @Operation(summary = "Change the status of an application")
    public ResponseEntity<ApiResponse<String>> changeApplicationStatus(@PathVariable("id") UUID id,@Valid @RequestBody AdminChangeApplicationStatusRequest request) {
        return ResponseEntity.ok(administratorService.changeApplicationStatus(id, request));
    }

    @PostMapping("/add-lecturer")
    @Operation(summary = "Add lecturer to school record")
    public ResponseEntity<ApiResponse<String>> addLecturer(@Valid @RequestBody AdminRegisterLecturerRequest request) {
        return ResponseEntity.ok(administratorService.registerALecturer(request));
    }

}
