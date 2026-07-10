package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateDepartmentRequest;
import com.nums.nexusums.faculty.dto.request.UpdateDepartmentRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentDTOResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.dto.response.ProgramSummaryResponse;
import com.nums.nexusums.faculty.mapper.DepartmentMapper;
import com.nums.nexusums.faculty.mapper.ProgramMapper;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.DepartmentRepository;
import com.nums.nexusums.faculty.repository.FacultyRepository;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.faculty.service.DepartmentService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.dto.response.StudentResponse;
import com.nums.nexusums.user.mapper.LecturerMapper;
import com.nums.nexusums.user.mapper.StudentMapper;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.Student;
import com.nums.nexusums.user.repository.LecturerRepository;
import com.nums.nexusums.user.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final ProgramRepository programRepository;
    private final FacultyRepository facultyRepository;
    private final ProgramMapper programMapper;
    private final DepartmentMapper departmentMapper;
    private final LecturerRepository lecturerRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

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
        Department department = getDepartmentByIdOrThrowNotFoundException(departmentId);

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

    private Department getDepartmentByIdOrThrowNotFoundException(UUID departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with ID: " + departmentId));
    }

    @PreAuthorize("hasAnyRole('ADMINISTRATOR', 'SUPER_ADMIN')")
    @Override
    public void deActivateDepartment(UUID departmentId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(departmentId);
        department.setStatus(StatusType.INACTIVE);
        departmentRepository.save(department);
    }

    @Override
    public ApiResponse<DepartmentDTOResponse> getDepartmentById(UUID id) {
        Department department = getDepartmentByIdOrThrowNotFoundException(id);
        DepartmentDTOResponse response = departmentMapper.toResponse(department);
        return ApiResponse.of(response, "Department fetched");
    }

    @Override
    public ApiPaginatedResponse<DepartmentDTOResponse> getAllDepartments(Pageable pageable) {
        Page<Department> departments = departmentRepository.findAll(pageable);
        Page<DepartmentDTOResponse> responses = departments.map(departmentMapper::toResponse);

        return ApiPaginatedResponse.fromPage(responses);
    }

    @Transactional
    @Override
    public ApiResponse<DepartmentDTOResponse> activateDepartment(UUID deptId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        if(department.getStatus() == StatusType.ACTIVE) {
            return ApiResponse.of(departmentMapper.toResponse(department));
        }
        department.setStatus(StatusType.ACTIVE);
        Department updated = departmentRepository.save(department);

        return ApiResponse.of(departmentMapper.toResponse(updated));
    }

    @Override
    public ApiPaginatedResponse<ProgramSummaryResponse> getAllDepartmentPrograms(UUID deptId, Pageable pageable) {
        Page<Program> programs = programRepository.findByDepartmentId(deptId, pageable);
        Page<ProgramSummaryResponse> response = programs.map(programMapper::toSummary);

        return ApiPaginatedResponse.fromPage(response, "Programs fetched.");
    }

    @Override
    public ApiPaginatedResponse<LecturerDTOResponse> getDepartmentLecturers(UUID deptId, Pageable pageable) {
        Page<Lecturer> lecturers = lecturerRepository.findByAssignedDepartmentId(deptId, pageable);
        Page<LecturerDTOResponse> response = lecturers.map(LecturerMapper::toResponse);
        return ApiPaginatedResponse.fromPage(response, "Departments lecturers fetched.");
    }

    @Override
    public ApiPaginatedResponse<StudentResponse> getDepartmentStudents(UUID deptId, Pageable pageable) {
        Page<Student> students = studentRepository.findByEnrolledProgram_Department_Id(deptId, pageable);
        Page<StudentResponse> response = students.map(studentMapper::toResponse);
        return ApiPaginatedResponse.fromPage(response, "Students fetched.");
    }

    @Transactional
    @Override
    public ApiResponse<String> assignLecturerToDepartment(UUID deptId, UUID lecturerId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        Lecturer lecturer = getLecturerOrThrowNotFoundException(lecturerId);

        lecturer.setAssignedDepartment(department);
        lecturerRepository.save(lecturer);
        return ApiResponse.of("Lecturer successfully assigned");
    }

    @Override
    public ApiResponse<String> assignDeptHod(UUID deptId, UUID lecturerId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        Lecturer lecturer = getLecturerOrThrowNotFoundException(lecturerId);

        if(!lecturer.getAssignedDepartment().getId().equals(department.getId())) {
            throw new BadRequestException("Lecturer must belong to this department");
        }

        department.setHeadOfDepartment(lecturer);
        departmentRepository.save(department);

        return ApiResponse.of("HOD successfully updated");
    }

    private Lecturer getLecturerOrThrowNotFoundException(UUID lecturerId) {
        return lecturerRepository.findById(lecturerId)
                .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with ID: " + lecturerId));
    }

    @Override
    public ApiResponse<String> removeLecturerFromDept(UUID deptId, UUID lecturerId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        Lecturer lecturer = getLecturerOrThrowNotFoundException(lecturerId);

        if(!department.getId().equals(lecturer.getAssignedDepartment().getId())) {
            throw new BadRequestException("This Lecturer do not belong to this department");
        }
        lecturer.setAssignedDepartment(null);
        lecturerRepository.save(lecturer);
        return ApiResponse.of("Lecturer removed from department");
    }

    @Override
    public ApiResponse<LecturerDTOResponse> getDepartmentHod(UUID deptId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        Lecturer hod = department.getHeadOfDepartment();
        LecturerDTOResponse response = LecturerMapper.toResponse(hod);

        return ApiResponse.of(response);
    }

    @Override
    public ApiResponse<String> removeDepartmentHod(UUID deptId) {
        Department department = getDepartmentByIdOrThrowNotFoundException(deptId);
        department.setHeadOfDepartment(null);
        departmentRepository.save(department);

        return ApiResponse.of("HOD successfully removed");
    }
}