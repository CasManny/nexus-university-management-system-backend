package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateProgramRequest;
import com.nums.nexusums.faculty.dto.request.ProgramFilterCriteria;
import com.nums.nexusums.faculty.dto.request.UpdateProgramRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramStatsResponse;
import com.nums.nexusums.faculty.mapper.CourseMapper;
import com.nums.nexusums.faculty.mapper.ProgramMapper;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.CourseRepository;
import com.nums.nexusums.faculty.repository.DepartmentRepository;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.faculty.service.ProgramService;
import com.nums.nexusums.faculty.specifications.ProgramSpecification;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.response.StudentResponse;
import com.nums.nexusums.user.mapper.StudentMapper;
import com.nums.nexusums.user.model.Student;
import com.nums.nexusums.user.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProgramServiceImpl implements ProgramService {
    private final ProgramRepository programRepository;
    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ProgramMapper programMapper;
    private final CourseMapper courseMapper;
    private final StudentMapper studentMapper;

    @Override
    public ApiResponse<ProgramDTOResponse> createProgram(CreateProgramRequest request) {
        boolean departmentAlreadyExist = departmentRepository.existsByNameIgnoreCaseAndId(request.name(), request.departmentId());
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
    public ApiResponse<ProgramDTOResponse> updateProgram(UUID programId, UpdateProgramRequest request) {
        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + programId));

        if(!program.getName().equalsIgnoreCase(request.name())) {
            program.setName(request.name());
        }

        if(!program.getDegree().name().equalsIgnoreCase(request.degree().getDegreeLabel())) {
            program.setDegree(request.degree());
            program.setDuration(request.degree().getDuration());
        }

        if(request.departmentId() != null) {
            Department department = departmentRepository.findById(request.departmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID:" + request.departmentId()));

            program.setDepartment(department);
        }

        ProgramDTOResponse response = programMapper.toResponse(program);
        return ApiResponse.of(response, "Program updated successfully");
    }


    @PreAuthorize("hasAnyRole('ADMINISTRATOR', 'SUPER_ADMIN')")
    @Override
    public void deactivateProgram(UUID programId) {
        programRepository.deleteById(programId);
    }

    @Override
    public ApiResponse<ProgramDTOResponse> getProgramById(UUID programId) {
        Program program = programRepository.findById(programId).orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: "+ programId));
        ProgramDTOResponse response = programMapper.toResponse(program);

        return ApiResponse.of(response, "Program details fetched");
    }

    @Override
    public ApiPaginatedResponse<ProgramDTOResponse> getAllPrograms(ProgramFilterCriteria criteria, Pageable pageable) {

        Specification<Program> spec = ProgramSpecification.filterProgram(criteria.name(), criteria.status(), criteria.degree(), criteria.departmentId());
        Page<Program> programs = programRepository.findAll(spec, pageable);
        Page<ProgramDTOResponse> response = programs.map(programMapper::toResponse);

        return ApiPaginatedResponse.fromPage(response, "Fetched successfully");
    }

    @Override
    public ApiPaginatedResponse<CourseDTOResponse> getProgramCourse(UUID programId, Pageable pageable) {
        Page<Course> courses = courseRepository.findByProgramId(programId, pageable);
        Page<CourseDTOResponse> response = courses.map(courseMapper::toResponse);
        return ApiPaginatedResponse.fromPage(response, "courses fetched successfully");
    }

    @Override
    public ApiPaginatedResponse<StudentResponse> getStudentsEnrolledInProgram(UUID programId, Pageable pageable) {
        Page<Student> students = studentRepository.findByEnrolledProgram(programId, pageable);
        Page<StudentResponse> response = students.map(studentMapper::toResponse);

        return ApiPaginatedResponse.fromPage(response, "Students enrolled fetched successfully");
    }

    @Override
    public ApiResponse<ProgramStatsResponse> getProgramStats(UUID programId) {
        long totalStudents = studentRepository.countByEnrolledProgramId(programId);
        long totalCourses = courseRepository.countByProgramId(programId);
        long creditUnits = courseRepository.sumProgramCreditUnits(programId);
        ProgramStatsResponse response = ProgramStatsResponse.builder()
                .totalCourses(totalCourses)
                .totalCreditsUnits(creditUnits)
                .totalStudents(totalStudents)
                .build();
        return ApiResponse.of(response, "Program stats");
    }

    private Department getDepartmentOrThrowNotFoundException(UUID departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));
    }
}
