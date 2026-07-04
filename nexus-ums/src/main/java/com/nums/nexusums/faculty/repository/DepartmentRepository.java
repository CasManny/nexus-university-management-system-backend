package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface DepartmentRepository extends JpaRepository<Department, UUID> {
    boolean existsByNameIgnoreCaseAndFacultyId(String name,UUID facultyId);
    boolean existsByNameIgnoreCaseAndId(String name, UUID departmentId);

    @Query("""
            SELECT d FROM Department d WHERE d.faculty.id = :facultyId
            """)
    Page<Department> findDepartmentsByFaculty(@Param("facultyId") UUID facultyId, Pageable page);

    long countByFacultyId(UUID facultyId);
}
