package com.example.portfolio_be.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.portfolio_be.domain.Project;
import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.response.ProjectResponse;
import com.example.portfolio_be.mapper.ProjectMapper;
import com.example.portfolio_be.repository.ProjectRepository;
import com.example.portfolio_be.service.ProjectService;
import com.example.portfolio_be.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final UserService userService;
    private final ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(String title, String description, LocalDate date,
            String thumbnailUrl, List<String> tags) {
        User currentUser = userService.getCurrentUser();

        Project project = Project.builder()
                .title(title)
                .description(description)
                .date(date)
                .thumbnailUrl(thumbnailUrl)
                .tags(tags)
                .user(currentUser)
                .build();

        return projectMapper.toResponse(projectRepository.save(project));
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(projectMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project không tồn tại với id: " + id));
        return projectMapper.toResponse(project);
    }

    @Override
    public ProjectResponse updateProject(Long id, String title, String description, LocalDate date,
            String thumbnailUrl, List<String> tags) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Project không tồn tại với id: " + id));

        if (title != null && !title.isBlank())
            project.setTitle(title);
        if (description != null && !description.isBlank())
            project.setDescription(description);
        if (date != null)
            project.setDate(date);
        if (tags != null && !tags.isEmpty())
            project.setTags(tags);
        if (thumbnailUrl != null && !thumbnailUrl.isBlank())
            project.setThumbnailUrl(thumbnailUrl);

        return projectMapper.toResponse(projectRepository.save(project));
    }

    @Override
    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new IllegalArgumentException("Project không tồn tại với id: " + id);
        }
        projectRepository.deleteById(id);
    }
}
