package com.example.portfolio_be.service;

import java.time.LocalDate;
import java.util.List;

import com.example.portfolio_be.dto.response.ProjectResponse;

public interface ProjectService {
    ProjectResponse createProject(String title, String description, LocalDate date, String thumbnailUrl,
            List<String> tags);

    List<ProjectResponse> getAllProjects();

    ProjectResponse getProjectById(Long id);

    ProjectResponse updateProject(Long id, String title, String description, LocalDate date,
            String thumbnailUrl, List<String> tags);

    void deleteProject(Long id);
}
