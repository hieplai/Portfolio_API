package com.example.portfolio_be.mapper;

import org.springframework.stereotype.Component;

import com.example.portfolio_be.domain.Skill;
import com.example.portfolio_be.dto.request.SkillRequest;
import com.example.portfolio_be.dto.response.SkillResponse;

@Component
public class SkillMapper {

    public SkillResponse toSkillResponse(Skill skill) {
        return SkillResponse.builder()
                .id(skill.getId())
                .name(skill.getName())
                .category(skill.getCategory())
                .build();
    }

    public Skill toSkill(SkillRequest request) {
        Skill skill = new Skill();
        updateSkillFromRequest(skill, request);
        return skill;
    }

    public void updateSkillFromRequest(Skill skill, SkillRequest request) {
        skill.setName(request.getName());
        skill.setCategory(request.getCategory());
    }
}
