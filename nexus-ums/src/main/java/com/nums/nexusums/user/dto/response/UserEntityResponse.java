package com.nums.nexusums.user.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserEntityResponse {
    private UUID id;
    private String email;
    private String userCode;
    private String applicationReference;
    private String phoneNumber;
}
