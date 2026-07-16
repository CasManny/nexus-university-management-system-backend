package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.EnrolledCourse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Set;
import java.util.UUID;

public interface CourseEnrollmentRepository extends JpaRepository<EnrolledCourse, UUID>, JpaSpecificationExecutor<EnrolledCourse> {
    boolean existsByStudentIdAndCourseId(UUID id, UUID id1);

    Page<EnrolledCourse> findByCourse_IdIn(Set<UUID> courseIds, Pageable pageable);

    boolean existsByCourseIdAndStudentId(UUID courseId, UUID studentId);
}
