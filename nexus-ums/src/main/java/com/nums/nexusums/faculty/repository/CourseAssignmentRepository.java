package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.CourseAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface CourseAssignmentRepository extends JpaRepository<CourseAssignment, UUID>, JpaSpecificationExecutor<CourseAssignment> {
    List<CourseAssignment> findByLecturerId(UUID id);
}
