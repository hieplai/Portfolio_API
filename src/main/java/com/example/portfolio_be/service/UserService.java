package com.example.portfolio_be.service;

import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.RegisterRequest;
import com.example.portfolio_be.dto.request.UserRequest;
import com.example.portfolio_be.dto.response.HomeResponse;
import com.example.portfolio_be.dto.response.RegisterResponse;
import com.example.portfolio_be.dto.response.UserResponse;

public interface UserService {
    UserResponse getUserById(Long id);

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

    void updateAvatar(Long userId, String objectName);

    User getCurrentUser();

    HomeResponse getHomeUserById(Long id);

    User register(RegisterRequest rq);

    void existsByEmail(String email);
}
