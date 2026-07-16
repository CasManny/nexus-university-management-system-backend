package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.BadRequestException;
import com.nums.nexusums.exception.ResourceAlreadyExistsException;
import com.nums.nexusums.security.JwtService;
import com.nums.nexusums.shared.ApiResponse;
import com.nums.nexusums.user.dto.request.ChangePasswordRequest;
import com.nums.nexusums.user.dto.request.LoginRequest;
import com.nums.nexusums.user.dto.request.RegisterRequest;
import com.nums.nexusums.user.dto.response.AuthResponse;
import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.mapper.UserMapper;
import com.nums.nexusums.user.model.UserEntity;
import com.nums.nexusums.user.repository.UserRepository;
import com.nums.nexusums.user.service.AuthService;
import com.nums.nexusums.user.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserEntityService userEntityService;

    @Override
    public AuthResponse loginUser(LoginRequest request) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword());
        Authentication auth = authenticationManager.authenticate(token);
        UserEntity user = (UserEntity) auth.getPrincipal();
        String accessToken = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .accessToken(accessToken)
                .email(user.getEmail())
                .build();
    }

    @Override
    public ApiResponse<UserEntityResponse> registerUser(RegisterRequest request) {
        Optional<UserEntity> existingUser = userRepository
                .findUserByEmailIgnoreCase(request.getEmail());
        if (existingUser.isPresent()) {
            throw new ResourceAlreadyExistsException("User with this email already exist");
        }
        UserEntity newUser = UserEntity.builder()
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .fullName(request.getFullName())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .address(request.getAddress())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        UserEntity savedUser = userRepository.save(newUser);

        UserEntityResponse data = userMapper.toUserEntityResponse(savedUser);

        return ApiResponse.of(data, "user created successfully");
    }

    @Override
    public ApiResponse<String> changePassword(ChangePasswordRequest request) {
        UserEntity currentUser = userEntityService.getCurrentUser();

        boolean isPasswordCorrect = passwordEncoder.matches(request.getCurrentPassword(), currentUser.getPassword());

        if(!isPasswordCorrect) {
            throw new BadRequestException("Password does not match");
        }

        boolean passwordsMatches = request.getNewPassword().equals(request.getConfirmPassword());
        if(!passwordsMatches) {
            throw new BadRequestException("New passwords do not match");
        }


        if(passwordEncoder.matches(request.getNewPassword(), currentUser.getPassword())) {
            throw new BadRequestException("You are not re-use old password again");
        }

        currentUser.setPassword(passwordEncoder.encode(request.getNewPassword()));

        UserEntity savedUser = userRepository.save(currentUser);


        return ApiResponse.of(null, "Password successfully changed");
    }
}
