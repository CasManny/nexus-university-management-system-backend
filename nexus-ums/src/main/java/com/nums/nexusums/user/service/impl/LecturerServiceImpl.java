package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.faculty.dto.response.CourseEnrollmentResponse;
import com.nums.nexusums.faculty.dto.response.CourseSummary;
import com.nums.nexusums.faculty.dto.response.LecturerDTOResponse;
import com.nums.nexusums.faculty.mapper.CourseEnrollmentMapper;
import com.nums.nexusums.faculty.mapper.CourseMapper;
import com.nums.nexusums.faculty.model.Course;
import com.nums.nexusums.faculty.model.CourseAssignment;
import com.nums.nexusums.faculty.model.EnrolledCourse;
import com.nums.nexusums.faculty.repository.CourseAssignmentRepository;
import com.nums.nexusums.faculty.repository.CourseEnrollmentRepository;
import com.nums.nexusums.specification.CourseAssignmentSpecification;
import com.nums.nexusums.specification.EnrolledCourseSpecification;
import com.nums.nexusums.shared.ApiPaginatedResponse;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.AssignedCourseSearchCriteria;
import com.nums.nexusums.user.dto.request.ViewStudentOfferedCourseCriteria;
import com.nums.nexusums.user.mapper.LecturerMapper;
import com.nums.nexusums.user.model.Lecturer;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.LecturerRepository;
import com.nums.nexusums.user.service.LecturerService;
import com.nums.nexusums.user.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LecturerServiceImpl implements LecturerService {
    private final UserEntityService userEntityService;
    private final LecturerRepository lecturerRepository;
    private final CourseAssignmentRepository courseAssignmentRepository;
    private final CourseMapper courseMapper;
    private final CourseEnrollmentRepository enrollmentRepository;
    private final CourseEnrollmentMapper courseEnrollmentMapper;

    @Override
    public ApiResponse<LecturerDTOResponse> getLecturerProfile() {
        Lecturer lecturer = getCurrentLecturer();

        LecturerDTOResponse response = LecturerMapper.toResponse(lecturer);
        return ApiResponse.of(response, "Lecturer fetched");
    }

    @Override
    public ApiResponse<List<CourseSummary>> viewAssignedCourses(AssignedCourseSearchCriteria criteria) {
        Lecturer lecturer = getCurrentLecturer();

        Specification<CourseAssignment> spec = CourseAssignmentSpecification.filterCourseAssignment(lecturer.getId(), criteria.semester(), criteria.year());

        List<CourseAssignment> assignments = courseAssignmentRepository.findAll(spec);

        List<CourseSummary> courses = assignments
                .stream()
                .map(CourseAssignment::getCourse)
                .map(courseMapper::toSummary)
                .toList();

        return ApiResponse.of(courses, "courses fetched");
    }

    @Override
    public ApiPaginatedResponse<CourseEnrollmentResponse> viewStudentsOfferingCourse(ViewStudentOfferedCourseCriteria criteria, Pageable pageable) {
        Lecturer lecturer = getCurrentLecturer();
        List<CourseAssignment> assignments = courseAssignmentRepository.findByLecturerId(lecturer.getId());

        Set<UUID> courseIds = assignments
                .stream()
                .map(CourseAssignment::getCourse)
                .map(Course::getId)
                .collect(Collectors.toSet());

        Specification<EnrolledCourse> spec = EnrolledCourseSpecification
                .filterEnrolledCourse(courseIds, criteria.academicYear(), criteria.semester(), criteria.studentName(), criteria.courseCode());


        Page<EnrolledCourse> enrollments = enrollmentRepository.findAll(spec, pageable);

        Page<CourseEnrollmentResponse> responses = enrollments.map(courseEnrollmentMapper::toResponse);

        return ApiPaginatedResponse.fromPage(responses, "Student enrollments");
    }

    private Lecturer getCurrentLecturer() {
        UserEntity currentUser = userEntityService.getCurrentUser();
        return lecturerRepository.findByUserId(currentUser.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Lecturer not found with ID: " + currentUser.getId()));
    }
}
