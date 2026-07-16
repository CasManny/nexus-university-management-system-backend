package com.nums.nexusums.user.dto.request;

import com.nums.nexusums.user.types.GenderType;
import com.nums.nexusums.user.types.StaffDesignation;
import com.nums.nexusums.user.types.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record AdminRegisterLecturerRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,

        @NotBlank(message = "Phone number is required")
        String phoneNumber,

        @NotBlank(message = "Full name is required")
        String fullName,


        @NotNull(message = "Gender is required")
        GenderType gender,

        @NotBlank(message = "Address is required")
        String address,

        @NotNull(message = "Date of birth is required")
        LocalDate dateOfBirth,

        @NotNull(message = "User role is required")
        UserRole role,

        @NotNull(message = "Staff designation is required")
        StaffDesignation designation
) {}
