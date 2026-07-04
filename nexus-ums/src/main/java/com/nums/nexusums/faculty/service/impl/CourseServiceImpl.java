package com.nums.nexusums.faculty.service.impl;

import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.request.CreateCourseRequest;
import com.nums.nexusums.faculty.dto.request.UpdateCourseRequest;
import com.nums.nexusums.faculty.dto.response.CourseDTOResponse;
import com.nums.nexusums.faculty.mapper.CourseMapper;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.Program;
import com.nums.nexusums.faculty.repository.CourseRepository;
import com.nums.nexusums.faculty.repository.ProgramRepository;
import com.nums.nexusums.faculty.service.CourseService;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ProgramRepository programRepository;
    private final CourseMapper courseMapper;

    @Override
    public ApiResponse<CourseDTOResponse> createCourse(CreateCourseRequest request) {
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
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));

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
    public void deleteCourse(UUID courseId) {
        courseRepository.deleteById(courseId);

    }

    @Override
    public ApiResponse<CourseDTOResponse> getCourseById(UUID courseId) {
        return null;
    }

    @Override
    public ApiPaginatedResponse<Page<CourseDTOResponse>> getAllCourse() {
        return null;
    }

    @Override
    public ApiResponse<CourseDTOResponse> assignCourseToDepartment(UUID courseId, UUID departmentId) {
        return null;
    }

    @Override
    public ApiResponse<CourseDTOResponse> assignCourseToLecture(UUID courseId, UUID lecturerId) {
        return null;
    }

    @Override
    public ApiPaginatedResponse<Page<CourseDTOResponse>> viewStudentsInCourse(UUID courseId) {
        return null;
    }
}
