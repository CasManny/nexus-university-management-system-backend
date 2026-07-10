package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    @EntityGraph(attributePaths = {"user"})
    Page<Student> findByEnrolledProgram_Department_Faculty_Id(UUID facultyId, Pageable pageable);

    long countByEnrolledProgram_Department_Faculty_Id(UUID facultyId);

    @EntityGraph(attributePaths = {"user"})
    Page<Student> findByEnrolledProgram_Department_Id(UUID deptId, Pageable pageable);

    Page<Student> findByEnrolledProgram(UUID programId, Pageable pageable);

    long countByEnrolledProgramId(UUID programId);
}
