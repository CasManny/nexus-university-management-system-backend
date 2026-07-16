package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.Department;
import com.nums.nexusums.faculty.model.EnrolledCourse;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.CourseEnrollmentRepository;
import com.nums.nexusums.faculty.repository.CourseRepository;
import com.nums.nexusums.faculty.types.SemesterType;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.shared.Level;
import com.nums.nexusums.shared.util.StaffIdGenerator;
import com.nums.nexusums.shared.util.StudentMatricGenerator;
import com.nums.nexusums.specification.ApplicationSpecification;
import com.nums.nexusums.specification.StudentSpecification;
import com.nums.nexusums.user.dto.request.*;
import com.nums.nexusums.user.dto.response.ApplicationDTOResponse;
import com.nums.nexusums.user.dto.response.ApplicationDetails;
import com.nums.nexusums.user.dto.response.StudentSummaryResponse;
import com.nums.nexusums.user.mapper.ApplicationMapper;
import com.nums.nexusums.user.mapper.StudentMapper;
import com.nums.nexusums.user.model.Application;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.Student;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.ApplicationRepository;
import com.nums.nexusums.user.repository.LecturerRepository;
import com.nums.nexusums.user.repository.StudentRepository;
import com.nums.nexusums.user.repository.UserRepository;
import com.nums.nexusums.user.service.AdministratorService;
import com.nums.nexusums.user.types.ApplicationStatus;
import com.nums.nexusums.user.types.StaffDesignation;
import com.nums.nexusums.user.types.StudentStatus;
import com.nums.nexusums.user.types.UserRole;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdministratorServiceImpl implements AdministratorService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentMapper studentMapper;
    private final CourseEnrollmentRepository courseEnrollmentRepository;
    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;
    private final PasswordEncoder passwordEncoder;
    private final LecturerRepository lecturerRepository;
    private final UserRepository userRepository;

    @Override
    public ApiResponse<String> registerCourseForStudent(AdminRegisterCourseRequest request) {
        // TODO: check if there is any pending fees

        Student student = studentRepository.findByMatricNo(request.matricNo())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with Matic No. " + request.matricNo()));

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        boolean alreadyRegistered = courseEnrollmentRepository.existsByCourseIdAndStudentId(course.getId(),student.getId());
        if(alreadyRegistered) {
            throw new BadRequestException("Student have already registered for this course");
        }

        EnrolledCourse enrolledCourse = EnrolledCourse.builder()
                .academicYear(request.academicYear())
                .student(student)
                .course(course)
                .build();

        courseEnrollmentRepository.save(enrolledCourse);

        return ApiResponse.of(null, "Course registered successfully");
    }

    @Override
    public ApiPaginatedResponse<StudentSummaryResponse> searchForStudent(AdminSearchStudentCriteria criteria, Pageable pageable) {
        Specification<Student> spec = StudentSpecification.filterStudent(criteria.matricNo(), criteria.programId(),criteria.level(),criteria.admissionSession());
        Page<Student> students = studentRepository.findAll(spec, pageable);

        Page<StudentSummaryResponse> response = students.map(studentMapper::toStudentSummary);
        return ApiPaginatedResponse.fromPage(response, "students fetched");
    }

    @Transactional
    @Override
    public ApiResponse<String> graduateAStudent(UUID studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        student.setStatus(StudentStatus.GRADUATED);
        return ApiResponse.of(null, "Student status have been set to graduated");
    }

    @Override
    public ApiPaginatedResponse<ApplicationDTOResponse> viewAllApplications(AdminSearchApplicationCriteria criteria, Pageable pageable) {
        Specification<Application> spec = ApplicationSpecification.filterApplication(criteria.startDate(), criteria.endDate(), criteria.programId(), criteria.status());
        Page<Application> applications = applicationRepository.findAll(spec, pageable);

        Page<ApplicationDTOResponse> responses = applications.map(applicationMapper::toResponse);

        return ApiPaginatedResponse.fromPage(responses, "Applications fetched");
    }

    @Override
    public ApiResponse<ApplicationDetails> viewApplicationById(UUID applicationId) {
        Application application = getApplicationByIdOrThrowNotFoundException(applicationId);

        ApplicationDetails response = applicationMapper.toDetails(application);
        return ApiResponse.of(response);
    }

    @Override
    public ApiResponse<String> approveApplication(UUID applicationId) {
        Application application = getApplicationByIdOrThrowNotFoundException(applicationId);

        application.setApplicationStatus(ApplicationStatus.ADMITTED);
        Program appliedProgram = application.getProgrammeApplied();
        Department department = appliedProgram.getDepartment();
        String matricNumber = generateUniqueMatricNo(department.getCode());
        int currentYear = Year.now().getValue();



        Student newStudent = Student.builder()
                .matricNo(matricNumber)
                .currentLevel(Level.LEVEL_100)
                .currentSemester(SemesterType.FIRST_SEMESTER.name())
                .admissionSession(currentYear)
                .user(application.getUser())
                .enrolledProgram(appliedProgram)
                .build();

        studentRepository.save(newStudent);
        return ApiResponse.of(null, "Application Approved");
    }

    private Application getApplicationByIdOrThrowNotFoundException(UUID applicationId) {
        return applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application Not found with ID " + applicationId));
    }

    @Transactional
    @Override
    public ApiResponse<String> changeApplicationStatus(UUID applicationId, AdminChangeApplicationStatusRequest request) {
        Application application = getApplicationByIdOrThrowNotFoundException(applicationId);

        if(request.status() == null || request.status() == ApplicationStatus.ADMITTED) {
            throw new BadRequestException("Admission cannot be granted with this endpoint");
        }
        application.setApplicationStatus(request.status());
        return ApiResponse.of(null, "Application status changed");
    }

    @Transactional
    @Override
    public ApiResponse<String> registerALecturer(AdminRegisterLecturerRequest request) {
        boolean emailAlreadyExists = userRepository.existsByEmail(request.email());

        if(emailAlreadyExists) {
            throw new BadRequestException("Email already exists");
        }

        UserEntity newUser = UserEntity.builder()
                .email(request.email())
                .password(passwordEncoder.encode("password"))
                .phoneNumber(request.phoneNumber())
                .fullName(request.fullName())
                .gender(request.gender())
                .address(request.address())
                .dateOfBirth(request.dateOfBirth())
                .roles(Set.of(request.role()))
                .build();

        UserEntity savedUser = userRepository.save(newUser);

        String staffId = generateUniqueStaffId(request.designation().getShortCode());

        Lecturer newLecturer = Lecturer.builder()
                .user(savedUser)
                .designation(request.designation())
                .staffId(staffId)
                .employmentDate(LocalDate.now())
                .build();


        lecturerRepository.save(newLecturer);

        return ApiResponse.of(null, "Lecturer registered");
    }

    private String generateUniqueMatricNo(String departmentCode) {
        String matricNo;
        boolean exists;

        do {
            matricNo = StudentMatricGenerator.generateMatricNumber(departmentCode);

            exists = studentRepository.existsByMatricNo(matricNo);

        } while (exists);
        return matricNo;
    }

    private String generateUniqueStaffId(String code) {
        String staffId;
        boolean exists;

        do {
            staffId = StaffIdGenerator.generate(code);
            exists = lecturerRepository.existsByStaffId(staffId);

        }while(exists);

        return staffId;
    }

}
