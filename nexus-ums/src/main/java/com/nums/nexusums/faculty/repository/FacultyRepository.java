package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Faculty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FacultyRepository extends JpaRepository<Faculty, UUID> {
    boolean existsByNameIgnoreCase(String name);
    Page<Faculty> findByName(String keyword, Pageable pageable);
}
