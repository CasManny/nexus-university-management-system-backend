package com.nums.nexusums.user.controller;

import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ApplicationRequest;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
@Tag(name = "Applications Management", description = "Endpoints to handle all applications lifecycle")
public class ApplicantController {
    private final ApplicationService applicationService;

    @Operation(summary = "Apply to a program")
    @PostMapping
    public ResponseEntity<ApiResponse<ApplicationDTOResponse>> apply(@Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.ok(applicationService.applyToProgram(request));
    }

    @Operation(summary = "Check application status")
    @GetMapping
    public ResponseEntity<ApiPaginatedResponse<ApplicationDTOResponse>> checkStatus(@PageableDefault(size = 10, page = 0)Pageable pageable) {
        return ResponseEntity.ok(applicationService.getApplicationStatus(pageable));
    }

}
