package com.nums.nexusums.user.service.impl;

import com.nums.nexusums.exception.UserNotFoundException;
import com.nums.nexusums.user.repository.UserRepository;
import com.nums.nexusums.user.service.UserEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserEntityServiceImpl implements UserEntityService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository
                .findUserByEmailIgnoreCase(email)
                .orElseThrow(() -> new UserNotFoundException("user not found"));
    }
}
