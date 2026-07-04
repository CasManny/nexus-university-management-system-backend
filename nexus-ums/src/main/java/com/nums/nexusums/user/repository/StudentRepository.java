package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    @EntityGraph(attributePaths = {"user", "department"})
    Page<Student> findByDepartment_Faculty_Id(UUID facultyId, Pageable pageable);

    long countByDepartment_Faculty_Id(UUID facultyId);
}
