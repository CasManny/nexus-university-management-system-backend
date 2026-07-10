package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApplicantRepository extends JpaRepository<Application, UUID> {
    boolean existsByUserIdAndAdmissionYear(UUID id, int year);
    Page<Application> findByUserId(UUID id, Pageable pageable);
}
