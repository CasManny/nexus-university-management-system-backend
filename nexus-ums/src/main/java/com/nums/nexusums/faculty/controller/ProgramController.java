package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.dto.request.CreateProgramRequest;
import com.nums.nexusums.faculty.dto.request.UpdateProgramRequest;
import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.faculty.service.ProgramService;
import com.nums.nexusums.shared.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/programs")
@Tag(
        name = "Program Management",
        description = "Endpoints for creating, updating, and deleting academic programs."
)
public class ProgramController {

    private final ProgramService programService;

    @Operation(
            summary = "Create a new academic program",
            description = "Creates a new academic program under a department."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<ProgramDTOResponse>> createProgram(
            @Valid @RequestBody CreateProgramRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(programService.createProgram(request));
    }

    @Operation(
            summary = "Update an academic program",
            description = "Updates an existing academic program using its unique identifier."
    )
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ProgramDTOResponse>> updateProgram(
            @Parameter(
                    description = "Unique identifier of the program",
                    required = true,
                    example = "d290f1ee-6c54-4b01-90e6-d701748f0851"
            )
            @PathVariable("id") UUID programId,
            @Valid @RequestBody UpdateProgramRequest request
    ) {
        return ResponseEntity.ok(programService.updateProgram(programId, request));
    }

    @Operation(
            summary = "Delete an academic program",
            description = "Deletes an academic program by its unique identifier."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgram(
            @Parameter(
                    description = "Unique identifier of the program",
                    required = true,
                    example = "d290f1ee-6c54-4b01-90e6-d701748f0851"
            )
            @PathVariable("id") UUID id
    ) {
        programService.deactivateProgram(id);
        return ResponseEntity.noContent().build();
    }
}