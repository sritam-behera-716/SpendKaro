package com.spendkaro.user.service;

import com.spendkaro.common.exception.resource.ResourceConflictException;
import com.spendkaro.user.dto.RegisterRequest;
import com.spendkaro.user.dto.UserResponse;
import com.spendkaro.user.entity.User;
import com.spendkaro.user.mapper.UserMapper;
import com.spendkaro.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserResponse createUser(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceConflictException("Users email already exists");
        }

        User user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.passwordHash()));
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

}
