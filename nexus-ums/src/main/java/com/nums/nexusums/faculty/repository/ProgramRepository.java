package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Program;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface ProgramRepository extends JpaRepository<Program, UUID>, JpaSpecificationExecutor<Program> {
    Page<Program> findByDepartmentId(UUID deptId, Pageable pageable);
}
