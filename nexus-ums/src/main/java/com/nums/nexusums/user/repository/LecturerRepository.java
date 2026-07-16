package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.Lecturer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface LecturerRepository extends JpaRepository<Lecturer, UUID> {
    @Query("""
            SELECT l FROM Lecturer l WHERE l.assignedDepartment.faculty.id = :facultyId
            """)
    Page<Lecturer> findFacultyLectures(@Param("facultyId") UUID facultyId, Pageable pageable);

    long countByAssignedDepartment_Faculty_Id(UUID facultyId);

    Page<Lecturer> findByAssignedDepartmentId(UUID deptId, Pageable pageable);

    Optional<Lecturer> findByUserId(UUID id);
    Optional<Lecturer> findByStaffId(String staffId);

    boolean existsByStaffId(String staffId);
}
