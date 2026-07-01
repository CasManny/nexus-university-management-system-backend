package com.nums.nexusums.faculty.repository;

import com.nums.nexusums.faculty.model.Program;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProgramRepository extends JpaRepository<Program, UUID> {
}
