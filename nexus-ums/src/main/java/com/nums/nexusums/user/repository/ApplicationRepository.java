package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface ApplicationRepository extends JpaRepository<Application, UUID>, JpaSpecificationExecutor<Application> {
    boolean existsByUserIdAndAdmissionYear(UUID id, int year);
    Page<Application> findByUserId(UUID id, Pageable pageable);

    boolean existsByApplicationReference(String referenceNumber);
}
