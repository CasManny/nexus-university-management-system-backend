package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.mapper.DepartmentMapper;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.faculty.repository.DepartmentRepository;
import com.nums.nexusums.faculty.repository.FacultyRepository;
import com.nums.nexusums.faculty.service.DepartmentService;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.repository.LecturerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final FacultyRepository facultyRepository;
    private final DepartmentMapper departmentMapper;
    private final LecturerRepository lecturerRepository;

    @Override
    @Transactional
    public ApiResponse<DepartmentDTOResponse> createDepartment(CreateDepartmentRequest request) {
        boolean existsByName = departmentRepository
                .existsByNameIgnoreCaseAndFacultyId(request.name(), request.facultyId());
        if(existsByName) {
            throw new ResourceAlreadyExistsException("This Department name already exist in this Faculty.");
        }
        Faculty faculty = facultyRepository.findById(request.facultyId())
                .orElseThrow(() -> new ResourceNotFoundException("Faculty Not found with ID: " + request.facultyId()));

        Department department = Department.builder()
                .faculty(faculty)
                .name(request.name())
                .code(request.code())
                .build();

        Department savedDepartment = departmentRepository.save(department);

        DepartmentDTOResponse response = departmentMapper.toResponse(savedDepartment);

        return ApiResponse.of(response, "New Department created");
    }

    @Override
    @Transactional
    public ApiResponse<DepartmentDTOResponse> updateDepartment(UUID departmentId, UpdateDepartmentRequest request) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));

        if(!department.getName().equalsIgnoreCase(request.name())) {
            department.setName(request.name());
        }

        if(!department.getCode().equalsIgnoreCase(request.code())) {
            department.setCode(request.code());
        }

        if(request.facultyId() != null) {
            Faculty faculty = facultyRepository.findById(request.facultyId())
                    .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID:" + request.facultyId()));
            department.setFaculty(faculty);
        }

        if(request.hodId() != null && department.getHeadOfDepartment().getId() != request.hodId()) {
            Lecturer hod = lecturerRepository.findById(request.hodId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with ID:" + request.hodId()));

            department.setHeadOfDepartment(hod);
        }
        DepartmentDTOResponse response = departmentMapper.toResponse(department);

        return ApiResponse.of(response, "Department details updated successfully");
    }

    @PreAuthorize("hasAnyRole('ADMINISTRATOR', 'SUPER_ADMIN')")
    @Override
    public void deleteDepartment(UUID departmentId) {
        departmentRepository.deleteById(departmentId);
    }
}