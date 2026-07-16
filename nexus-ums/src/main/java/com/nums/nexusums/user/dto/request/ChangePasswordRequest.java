package com.nums.nexusums.user.dto.request;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ChangePasswordRequest {
    private String currentPassword;
    private String newPassword;
    private String confirmPassword;
}
