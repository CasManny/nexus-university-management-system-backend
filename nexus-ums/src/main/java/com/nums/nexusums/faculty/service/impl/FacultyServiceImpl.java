package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.exception.UnauthorizedException;
import com.nums.nexusums.faculty.dto.request.CreateFacultyRequest;
import com.nums.nexusums.faculty.dto.request.EditFacultyRequest;
import com.nums.nexusums.faculty.dto.response.DepartmentSummaryResponse;
import com.nums.nexusums.faculty.dto.response.FacultyDTOResponse;
import com.nums.nexusums.faculty.dto.response.FacultyStatsResponse;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.mapper.DepartmentMapper;
import com.nums.nexusums.faculty.mapper.FacultyMapper;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.Faculty;
import com.nums.nexusums.faculty.repository.DepartmentRepository;
import com.nums.nexusums.faculty.repository.FacultyRepository;
import com.nums.nexusums.faculty.service.FacultyService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import com.nums.nexusums.user.mapper.LecturerMapper;
import com.nums.nexusums.user.mapper.StudentMapper;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.Student;
import com.nums.nexusums.user.repository.LecturerRepository;
import com.nums.nexusums.user.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FacultyServiceImpl implements FacultyService {
    private final FacultyRepository facultyRepository;
    private final LecturerRepository lecturerRepository;
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final FacultyMapper facultyMapper;
    private final StudentMapper studentMapper;

    @Override
    public ApiResponse<FacultyDTOResponse> addFaculty(CreateFacultyRequest request) {
        boolean nameAlreadyExist = facultyRepository.existsByNameIgnoreCase(request.name());
        if(nameAlreadyExist) {
            throw new ResourceAlreadyExistsException("Faculty Name already exist");
        }

        Faculty newFaculty = facultyMapper.toEntity(request);
        Faculty savedFaculty = facultyRepository.save(newFaculty);
        FacultyDTOResponse response = facultyMapper.toResponseDTOWithDean(savedFaculty);
        return ApiResponse.of(response, "New Faculty created");
    }

    @Override
    @Transactional
    public ApiResponse<FacultyDTOResponse> editFacultyDetails(UUID facultyId, EditFacultyRequest request) {
        Faculty faculty = getFaultyOrThrowNotFoundException(facultyId);

        if(request.name() != null) {
            faculty.setName(request.name());
        }

        if(request.deanId() != null) {
            Lecturer lecturer = getLecturerWithIdOrThrowNotFoundException(request.deanId());
            faculty.setDean(lecturer);
        }

        FacultyDTOResponse response = facultyMapper.toResponseDTOWithDean(faculty);
        return ApiResponse.of(response, "Faculty details updated");
    }



    @Transactional
    @Override
    public void deactivateFaculty(UUID facultyId) {
        Faculty faculty = getFaultyOrThrowNotFoundException(facultyId);
        faculty.setStatus(StatusType.INACTIVE);
    }

    @Transactional
    @Override
    public void archiveFaculty(UUID facultyId) {
        Faculty faculty = getFaultyOrThrowNotFoundException(facultyId);
        faculty.setStatus(StatusType.ARCHIVED);
    }

    @Override
    public ApiPaginatedResponse<FacultyDTOResponse> getAllFaculties(Pageable pageable) {
        return null;
    }

    @Override
    public ApiResponse<FacultyDTOResponse> getFacultyById(UUID facultyId) {
        Faculty faculty = facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty not found with ID: " + facultyId));

        FacultyDTOResponse response = facultyMapper.toResponseDTOWithDean(faculty);
        return ApiResponse.of(response);
    }

    @Override
    public ApiPaginatedResponse<DepartmentSummaryResponse> getFaultyDepartments(UUID facultyId, Pageable pageable) {
        Page<Department> departments = departmentRepository.findDepartmentsByFaculty(facultyId, pageable);

        Page<DepartmentSummaryResponse> responses = departments.map(departmentMapper::toDepartmentSummaryWithoutHOD);

        return ApiPaginatedResponse.fromPage(responses);
    }


    @Override
    public ApiPaginatedResponse<LecturerDTOResponse> getFaultyLecturers(UUID facultyId, Pageable pageable) {
        Page<Lecturer> lecturers = lecturerRepository.findFacultyLectures(facultyId, pageable);
        Page<LecturerDTOResponse> responses = lecturers.map(LecturerMapper::toResponse);


        return ApiPaginatedResponse.fromPage(responses, "faculty lecturers fetched successfully");
    }

    @Override
    public ApiPaginatedResponse<StudentSummaryResponse> getFacultyStudents(UUID facultyId, Pageable pageable) {
        Page<Student> students = studentRepository.findByEnrolledProgram_Department_Faculty_Id(facultyId, pageable);
        Page<StudentSummaryResponse> responses = students.map(studentMapper::toStudentSummary);

        return ApiPaginatedResponse.fromPage(responses, "Faculty students fetched successfully");
    }

    @Override
    public ApiResponse<FacultyDTOResponse> assignFacultyDean(UUID facultyId, UUID deanId) {
        Lecturer dean = getLecturerWithIdOrThrowNotFoundException(deanId);

        Faculty faculty = getFaultyOrThrowNotFoundException(facultyId);

        Department assignDept = dean.getAssignedDepartment();
        if(assignDept == null || !assignDept.getFaculty().getId().equals(facultyId)) {
            throw new UnauthorizedException("Lecturer with ID: " + deanId + "Must belong to this faculty");
        }
        faculty.setDean(dean);
        Faculty savedFaculty = facultyRepository.save(faculty);

        return ApiResponse.of(facultyMapper.toResponseDTOWithDean(savedFaculty), "Dean assigned successfully");
    }

    private Lecturer getLecturerWithIdOrThrowNotFoundException(UUID deanId) {
        return lecturerRepository.findById(deanId)
                .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with ID:" + deanId));
    }

    @Transactional
    @Override
    public ApiResponse<FacultyDTOResponse> removeFacultyDean(UUID facultyId, UUID deanId) {
        Faculty faculty = getFaultyOrThrowNotFoundException(facultyId);
        Lecturer dean = getLecturerWithIdOrThrowNotFoundException(deanId);

        if(faculty.getDean() == null || !faculty.getDean().getId().equals(dean.getId())) {
            throw new BadRequestException("Lecturer with ID: " + deanId + "is not the current dean");
        }

        faculty.setDean(null);
        facultyRepository.save(faculty);

        return ApiResponse.of(facultyMapper.toResponseDTOWithDean(faculty));
    }

    @Override
    public ApiResponse<FacultyStatsResponse> getFacultyStats(UUID facultyId) {
        long totalDepartment = departmentRepository.countByFacultyId(facultyId);
        long totalLecturers = lecturerRepository.countByAssignedDepartment_Faculty_Id(facultyId);
        long totalStudents = studentRepository.countByEnrolledProgram_Department_Faculty_Id(facultyId);

        FacultyStatsResponse response = FacultyStatsResponse.builder()
                .totalDepartments(totalDepartment)
                .totalLecturers(totalLecturers)
                .totalStudents(totalStudents)
                .build();

        return ApiResponse.of(response, "Faculty stats fetched successfully");

    }

    @Override
    public ApiPaginatedResponse<FacultyDTOResponse> searchFaculty(String keyword, Pageable pageable) {
        Page<Faculty> faculties = facultyRepository.findByName(keyword, pageable);
        Page<FacultyDTOResponse> response = faculties.map(facultyMapper::toResponseDTOWithDean);
        return ApiPaginatedResponse.fromPage(response, "faculties fetched successfully");
    }

    private Faculty getFaultyOrThrowNotFoundException(UUID facultyId) {
        return facultyRepository.findById(facultyId)
                .orElseThrow(() -> new ResourceNotFoundException("Faculty Not found"));
    }
}
