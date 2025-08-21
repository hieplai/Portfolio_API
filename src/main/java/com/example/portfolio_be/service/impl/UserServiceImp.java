package com.example.portfolio_be.service.impl;

import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.RegisterRequest;
import com.example.portfolio_be.dto.request.UserRequest;
import com.example.portfolio_be.dto.response.HomeResponse;
import com.example.portfolio_be.dto.response.UserResponse;
import com.example.portfolio_be.controller.exception.EmailAlreadyExistsException;
import com.example.portfolio_be.controller.exception.NotFoundException;
import com.example.portfolio_be.mapper.UserMapper;
import com.example.portfolio_be.repository.UserRepository;
import com.example.portfolio_be.security.SecurityUtil;
import com.example.portfolio_be.service.MinioService;
import com.example.portfolio_be.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Autowired
    private MinioService minioService;

    public UserServiceImp(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public User register(RegisterRequest rq) throws UsernameNotFoundException {
        User user = User.builder()
                .password(rq.getPassword())
                .fullName(rq.getFullName())
                .avatarUrl(null)
                .bio(null)
                .experienceYears(0)
                .totalProjects(0)
                .email(rq.getEmail())
                .phoneNumber(rq.getPhone())
                .location(null)
                .skills(null)
                .experiences(null)
                .projects(null)
                .build();
        return userRepository.save(user);
    }

    @Override
    public HomeResponse getHomeUserById(Long id) {
        User user = getUserEntityOrThrow(id);
        HomeResponse response = HomeResponse.builder()
                .fullName(user.getFullName())
                .avatarUrl(user.getAvatarUrl())
                .bio(user.getBio())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .location(user.getLocation())
                .experienceYears(user.getExperienceYears())
                .totalProjects(user.getTotalProjects())
                .skills(user.getSkills())
                .experiences(user.getExperiences())
                .projects(user.getProjects())
                .build();
        return response;
    }

    public User handleGetUserByUserName(String userName) {
        User user = userRepository.findByEmail(userName);
        return user;
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = getUserEntityOrThrow(id);
        UserResponse response = userMapper.toUserResponse(user);

        if (user.getAvatarUrl() != null && !user.getAvatarUrl().isEmpty()) {
            String publicUrl = minioService.buildPublicUrl(minioService.getUserBucket(), user.getAvatarUrl());
            response.setAvatarUrl(publicUrl);
        }

        return response;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        User user = userMapper.toUser(request);
        User saved = userRepository.save(user);
        return userMapper.toUserResponse(saved);

    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = getUserEntityOrThrow(id);
        userMapper.updateUserFromRequest(user, request);
        User updated = userRepository.save(user);
        return userMapper.toUserResponse(updated);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public void updateAvatar(Long userId, String objectName) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy người dùng với id " + userId));
        user.setAvatarUrl(objectName);
        userRepository.save(user);
    }

    @Override
    public User getCurrentUser() {
        String login = SecurityUtil.getCurrentUserLogin()
                .orElseThrow(() -> new RuntimeException("No user logged in"));

        return userRepository.findByEmail(login);
    }

    private User getUserEntityOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    public void existsByEmail(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException("Email đã tồn tại");
        }
    }
}
