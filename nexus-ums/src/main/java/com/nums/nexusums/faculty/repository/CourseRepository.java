package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID> {
    boolean existsByCodeIgnoreCaseAndIdNot(String code, UUID id);
}
