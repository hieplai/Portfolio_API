package com.example.portfolio_be.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.portfolio_be.dto.request.ExperienceRequest;
import com.example.portfolio_be.dto.response.ExperienceResponse;

public interface ExperienceService {
    Page<ExperienceResponse> fetchAllExperience(Pageable pageable);

    ExperienceResponse fetchExperienceById(Long id);

    ExperienceResponse createExperience(ExperienceRequest experienceRequest);

    ExperienceResponse updateExperience(Long id, ExperienceRequest experienceRequest);

    void deleteExperinceById(Long id);
}
