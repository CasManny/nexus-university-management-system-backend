package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID>, JpaSpecificationExecutor<Course> {
    boolean existsByCodeIgnoreCaseAndIdNot(String code, UUID id);

    Page<Course> findByProgramId(UUID programId, Pageable pageable);

    long countByProgramId(UUID programId);

    @Query("""
    SELECT COALESCE(SUM(c.unit), 0) FROM Course c WHERE c.program.id = :programId
    """)
    long sumProgramCreditUnits(@Param("programId") UUID programId);

    boolean existsByCodeIgnoreCase(String code);
}
