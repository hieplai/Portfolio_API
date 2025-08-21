package com.example.portfolio_be.mapper;

import org.springframework.stereotype.Component;

import com.example.portfolio_be.domain.Project;
import com.example.portfolio_be.dto.response.ProjectResponse;

@Component
public class ProjectMapper {
    public ProjectResponse toResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(project.getDescription())
                .date(project.getDate())
                .thumbnailUrl(project.getThumbnailUrl())
                .tags(project.getTags())
                .build();
    }
}
