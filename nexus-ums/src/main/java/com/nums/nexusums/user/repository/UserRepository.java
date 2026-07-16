package com.nums.nexusums.user.repository;

import com.nums.nexusums.user.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    Optional<UserEntity> findUserByEmailIgnoreCase(String email);
    boolean existsByEmail(String email);
}
