package com.example.portfolio_be.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.portfolio_be.domain.Experience;
import com.example.portfolio_be.dto.request.ExperienceRequest;
import com.example.portfolio_be.dto.response.ExperienceResponse;

@Component
public class ExperienceMapper {
    public ExperienceResponse toExperienceResponse(Experience experience) {
        return ExperienceResponse.builder()
                .id(experience.getId())
                .company(experience.getCompany())
                .location(experience.getLocation())
                .position(experience.getPosition())
                .startDate(experience.getStartDate())
                .endDate(experience.getEndDate())
                .description(experience.getDescription())
                .build();
    }

    public List<ExperienceResponse> toListExperienceResponse(List<Experience> experiences) {
        return experiences.stream()
                .map(this::toExperienceResponse)
                .collect(Collectors.toList());

    }

    public void updateExperienceRequest(Experience experience, ExperienceRequest experienceRequest) {
        experience.setCompany(experienceRequest.getCompany());
        experience.setLocation(experienceRequest.getLocation());
        experience.setPosition(experienceRequest.getPosition());
        experience.setStartDate(experienceRequest.getStartDate());
        experience.setEndDate(experienceRequest.getEndDate());
        experience.setDescription(experienceRequest.getDescription());
    }
}
