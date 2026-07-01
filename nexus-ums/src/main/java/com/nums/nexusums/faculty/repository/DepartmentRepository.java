package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Department;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DepartmentRepository extends JpaRepository<Department, UUID> {
    boolean existsByNameIgnoreCaseAndFacultyId(String name,UUID facultyId);
    boolean existsByNameIgnoreCaseAndDepartmentId(String name, UUID departmentId);
}
