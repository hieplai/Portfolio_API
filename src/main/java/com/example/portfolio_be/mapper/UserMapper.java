package com.example.portfolio_be.mapper;

import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.UserRequest;
import com.example.portfolio_be.dto.response.UserResponse;

import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .avatarUrl(user.getAvatarUrl())
                .bio(user.getBio())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .location(user.getLocation())
                .experienceYears(user.getExperienceYears())
                .totalProjects(user.getTotalProjects())
                .build();
    }

    public User toUser(UserRequest request) {
        User user = new User();
        updateUserFromRequest(user, request);
        return user;
    }

    public void updateUserFromRequest(User user, UserRequest request) {
        user.setFullName(request.getFullName());
        user.setAvatarUrl(request.getAvatarUrl());
        user.setBio(request.getBio());
        user.setExperienceYears(request.getExperienceYears());
        user.setTotalProjects(request.getTotalProjects());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setLocation(request.getLocation());
    }
}
