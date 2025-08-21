package com.example.portfolio_be.dto.response;

import java.util.List;

import com.example.portfolio_be.domain.Experience;
import com.example.portfolio_be.domain.Project;
import com.example.portfolio_be.domain.Skill;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class HomeResponse {
    private String fullName;
    private String avatarUrl;
    private String bio;
    private String email;
    private String phoneNumber;
    private String location;
    private int experienceYears;
    private int totalProjects;
    private List<Skill> skills;
    private List<Experience> experiences;
    private List<Project> projects;
}
