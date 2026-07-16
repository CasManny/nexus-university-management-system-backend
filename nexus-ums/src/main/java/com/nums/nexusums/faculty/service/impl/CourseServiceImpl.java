package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.*;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.mapper.CourseMapper;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.CourseAssignment;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.CourseAssignmentRepository;
import com.nums.nexusums.faculty.repository.CourseRepository;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.faculty.service.CourseService;
import com.nums.nexusums.specification.CourseSpecification;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.shared.StatusType;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.repository.LecturerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ProgramRepository programRepository;
    private final CourseMapper courseMapper;
    private final LecturerRepository lecturerRepository;
    private final CourseAssignmentRepository courseAssignmentRepository;

    @Override
    public ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request) {
        boolean codeAlreadyExist = courseRepository.existsByCodeIgnoreCase(request.code());
        if(codeAlreadyExist) {
            throw new ResourceAlreadyExistsException("Code already exist in database");
        }
        Course newCourse = Course.builder()
                .code(request.code())
                .title(request.title())
                .unit(request.unit())
                .level(request.level())
                .build();

        Program program = programRepository.findById(request.programId())
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + request.programId()));

        newCourse.setProgram(program);
        Course savedCourse = courseRepository.save(newCourse);

        CourseDTOResponse response = courseMapper.toResponse(savedCourse);

        return ApiResponse.of(response, "New course created successfully");
    }

    @Transactional
    @Override
    public ApiResponse<CourseDTOResponse> updateCourse(UUID courseId, UpdateCourseRequest request) {
        Course course = getCourseByIdOrThrowNotFoundException(courseId);

        if(request.code() != null && !course.getCode().equalsIgnoreCase(request.code())) {
            boolean codeAlreadyExist = courseRepository.existsByCodeIgnoreCaseAndIdNot(request.code(), courseId);
            if(codeAlreadyExist) {
                throw new ResourceAlreadyExistsException("Another course exists already with this code" + request.code());
            }
            course.setCode(request.code());
        }

        if(request.title() != null && !course.getTitle().equalsIgnoreCase(request.title())) {
            course.setTitle(request.title());
        }

        if(request.semester() != null && course.getSemester() != request.semester()) {
            course.setSemester(request.semester());
        }

        if(request.unit() != null && Double.compare(request.unit(), course.getUnit()) != 0) {
            course.setUnit(request.unit());
        }

        if(request.level() != null && course.getLevel() != request.level()) {
            course.setLevel(request.level());
        }

        if(request.programId() != null && !course.getId().equals(request.programId())) {
            Program newProgram = programRepository.findById(request.programId())
                    .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + request.programId()));
            course.setProgram(newProgram);
        }

        CourseDTOResponse response = courseMapper.toResponse(course);

        return ApiResponse.of(response, "Course updated successfully");
    }

    @Override
    public void deactivateCourse(UUID courseId) {
        Course course = getCourseByIdOrThrowNotFoundException(courseId);

        course.setStatus(StatusType.INACTIVE);
        courseRepository.save(course);
    }


    @Override
    public ApiResponse<CourseDTOResponse> getCourseById(UUID courseId) {
        Course course = getCourseByIdOrThrowNotFoundException(courseId);
        CourseDTOResponse response = courseMapper.toResponse(course);
        return ApiResponse.of(response, "Course fetched");
    }

    @Override
    public ApiPaginatedResponse<CourseDTOResponse> getAllCourse(CourseFilterCriteria criteria, Pageable pageable) {
        Specification<Course> spec = CourseSpecification.filterCourse(criteria.code(), criteria.title(), criteria.semester(), criteria.level(), criteria.programId());
        Page<Course> courses = courseRepository.findAll(spec, pageable);
        Page<CourseDTOResponse> response = courses.map(courseMapper::toResponse);
        return ApiPaginatedResponse.fromPage(response, "Fetched courses");
    }

    @Override
    public ApiResponse<CourseDTOResponse> assignCourseToProgram(AssignCourseToProgramRequest request) {
        Course course = getCourseByIdOrThrowNotFoundException(request.courseId());
        Program program = programRepository.findById(request.programId())
                .orElseThrow(() -> new ResourceNotFoundException("Program not found with ID: " + request.programId()));

        course.setProgram(program);

        Course updated = courseRepository.save(course);
        CourseDTOResponse response = courseMapper.toResponse(updated);
        return ApiResponse.of(response, "course updated");
    }

    @Override
    public ApiResponse<String> assignCourseToLecture(AssignCourseRequest request) {
        Course course = getCourseByIdOrThrowNotFoundException(request.courseId());

        Lecturer lecturer = lecturerRepository.findByStaffId(request.staffId())
                .orElseThrow(() -> new ResourceNotFoundException("lecturer not found with ID: " + request.staffId()));

        UUID courseDeptId = (course.getProgram() != null && course.getProgram().getDepartment() != null)
                ? course.getProgram().getDepartment().getId() : null;

        UUID lecturerDeptId = (lecturer.getAssignedDepartment() != null)
                ? lecturer.getAssignedDepartment().getId() : null;

        if (courseDeptId == null || lecturerDeptId == null) {
            throw new BadRequestException("Cannot verify departmental alignment due to missing department configuration.");
        }

        if (!courseDeptId.equals(lecturerDeptId)) {
            throw new BadRequestException("Cross-departmental assignment is not allowed. Lecturer belongs to a different department.");
        }

        CourseAssignment assignment = CourseAssignment.builder()
                .lecturer(lecturer)
                .course(course)
                .build();

        courseAssignmentRepository.save(assignment);

        return ApiResponse.of(null, "Course assigned to lecturer successfully");
    }

    private Course getCourseByIdOrThrowNotFoundException(UUID courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));
    }


}
