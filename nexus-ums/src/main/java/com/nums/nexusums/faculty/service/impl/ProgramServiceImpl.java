package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateProgramRequest;
import com.nums.nexusums.faculty.dto.request.UpdateProgramRequest;
import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.faculty.mapper.ProgramMapper;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.DepartmentRepository;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.faculty.service.ProgramService;
import com.nums.nexusums.shared.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProgramServiceImpl implements ProgramService {
    private final ProgramRepository programRepository;
    private final DepartmentRepository departmentRepository;
    private final ProgramMapper programMapper;

    @Override
    public ApiResponse<ProgramDTOResponse> createDepartment(CreateProgramRequest request) {
        boolean departmentAlreadyExist = departmentRepository.existsByNameIgnoreCaseAndDepartmentId(request.name(), request.departmentId());
        if(departmentAlreadyExist) {
            throw new ResourceAlreadyExistsException("Program name already exists in this Department");
        }

        Department department = getDepartmentOrThrowNotFoundException(request.departmentId());

        Program newProgram = Program.builder()
                .name(request.name())
                .duration(request.degree().getDuration())
                .degree(request.degree())
                .department(department)
                .build();

        Program savedProgram = programRepository.save(newProgram);

        ProgramDTOResponse response = programMapper.toResponse(savedProgram);

        return ApiResponse.of(response, "New Program created successfully");
    }



    @Transactional
    @Override
    public ApiResponse<ProgramDTOResponse> updateDepartment(UUID programId, UpdateProgramRequest request) {
        Program program = programRepository.findById(programId).orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + programId));

        if(!program.getName().equalsIgnoreCase(request.name())) {
            program.setName(request.name());
        }

        return null;
    }

    @Override
    public void deleteDepartment(UUID departmentId) {

    }

    private Department getDepartmentOrThrowNotFoundException(UUID departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));
    }
}
