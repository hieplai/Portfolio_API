package com.example.portfolio_be.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.portfolio_be.dto.request.SkillRequest;
import com.example.portfolio_be.dto.response.SkillResponse;

public interface ISkillService {
    Page<SkillResponse> fetchAllSkill(Pageable pageable);

    SkillResponse fetchSkillById(Long id);

    SkillResponse createSkill(SkillRequest request);

    SkillResponse updateSkill(Long id, SkillRequest request);

    void deleteSkillById(Long id);
}
