package com.nums.nexusums.user.mapper;

import com.nums.nexusums.user.dto.response.UserEntityResponse;
import com.nums.nexusums.user.model.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserEntityResponse toUserEntityResponse(UserEntity user) {
        UserEntityResponse response = new UserEntityResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        if(user.getApplicationReference() != null) {
            response.setApplicationReference(user.getApplicationReference());
        }

        return response;

    }
}
