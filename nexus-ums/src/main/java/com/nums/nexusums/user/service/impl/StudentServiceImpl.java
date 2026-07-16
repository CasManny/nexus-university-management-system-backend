package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.faculty.mapper.CourseMapper;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.EnrolledCourse;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.CourseRepository;
import com.nums.nexusums.faculty.repository.CourseEnrollmentRepository;
import com.nums.nexusums.specification.CourseSpecification;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.RegisterCourseRequest;
import com.nums.nexusums.user.dto.request.StudentViewCourseCriteria;
import com.nums.nexusums.user.dto.request.UpdateProfileRequest;
import com.nums.nexusums.user.dto.response.StudentResponse;
import com.nums.nexusums.user.mapper.StudentMapper;
import com.nums.nexusums.user.model.Student;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.StudentRepository;
import com.nums.nexusums.user.service.StudentService;
import com.nums.nexusums.user.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final UserEntityService userEntityService;
    private final CourseEnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final StudentMapper studentMapper;

    @Override
    public ApiResponse<StudentResponse> getStudentProfile() {
        UserEntity currentUser = userEntityService.getCurrentUser();
        Student student = getStudentByUserOrThrowNotFoundException(currentUser);
        StudentResponse response = studentMapper.toResponse(student);
        return ApiResponse.of(response, "student profile");
    }

    private Student getStudentByUserOrThrowNotFoundException(UserEntity currentUser) {
        return studentRepository.findByUserId(currentUser.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found"));
    }

    @Override
    public ApiResponse<?> updateProfile(UpdateProfileRequest request) {
        return null;
    }

    @Override
    public ApiPaginatedResponse<CourseSummary> viewAllCoursesInAProgram(StudentViewCourseCriteria criteria, Pageable pageable) {
        UserEntity currentUser = userEntityService.getCurrentUser();
        Program studentProgram = getStudentEnrolledProgram(currentUser);

        Specification<Course> spec = CourseSpecification.filterCourse(criteria.code(), criteria.title(), criteria.semester(), criteria.level(), studentProgram.getId());

        Page<Course> courses = courseRepository.findAll(spec, pageable);

        Page<CourseSummary> response = courses.map(courseMapper::toSummary);

        return ApiPaginatedResponse.fromPage(response, "courses fetched");
    }

    @Override
    public ApiResponse<String> registerCourse(RegisterCourseRequest request) {
        UserEntity currentUser = userEntityService.getCurrentUser();
        Student student = getStudentByUserOrThrowNotFoundException(currentUser);

        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + request.courseId()));

        boolean studentAlreadyRegister = enrollmentRepository.existsByStudentIdAndCourseId(student.getId(), course.getId());
        if(studentAlreadyRegister) {
            throw new BadRequestException("You have already registered for this course");
        }

        EnrolledCourse enrolledCourse = EnrolledCourse.builder()
                .course(course)
                .student(student)
                .build();

        EnrolledCourse saved = enrollmentRepository.save(enrolledCourse);

        return ApiResponse.of(null, "Course registered");
    }

    private Program getStudentEnrolledProgram(UserEntity user) {
        Student student = getStudentByUserOrThrowNotFoundException(user);
        return student.getEnrolledProgram();
    }
}
