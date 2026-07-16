package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceNotFoundException;
import com.nums.nexusums.exception.UnauthorizedException;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ChangePasswordRequest;
import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.mapper.UserMapper;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.UserRepository;
import com.nums.nexusums.user.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserEntityServiceImpl implements UserEntityService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository
                .findUserByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));
    }

    @Override
    public ApiResponse<UserEntityResponse> getUserProfile(UserEntity userEntity) {
        log.info("user info {}", userEntity);
        Optional<UserEntity> existingUser = userRepository
                .findUserByEmailIgnoreCase(userEntity.getEmail());
        if(existingUser.isEmpty()) {
            throw new ResourceNotFoundException("User not found");
        }

        UserEntity user = existingUser.get();
        UserEntityResponse data = userMapper.toUserEntityResponse(user);

        return ApiResponse.of(data, "user data fetched successfully");
    }

    @Override
    public UserEntity getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !authentication.isAuthenticated()) {
            throw new UnauthorizedException("You must log in to proceed");
        }

        return (UserEntity) authentication.getPrincipal();
    }


}
