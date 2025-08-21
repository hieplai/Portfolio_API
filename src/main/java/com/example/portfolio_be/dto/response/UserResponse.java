package com.example.portfolio_be.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserResponse {
    private Long id;
    private String fullName;
    private String avatarUrl;
    private String bio;
    private int experienceYears;
    private int totalProjects;
    private String email;
    private String phoneNumber;
    private String location;
}
