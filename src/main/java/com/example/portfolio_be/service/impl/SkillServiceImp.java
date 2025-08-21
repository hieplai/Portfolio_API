package com.example.portfolio_be.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.portfolio_be.controller.exception.NotFoundException;
import com.example.portfolio_be.domain.Skill;
import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.SkillRequest;
import com.example.portfolio_be.dto.response.SkillResponse;
import com.example.portfolio_be.mapper.SkillMapper;
import com.example.portfolio_be.repository.SkillRepository;
import com.example.portfolio_be.service.ISkillService;
import com.example.portfolio_be.service.UserService;

@Service
public class SkillServiceImp implements ISkillService {

    @Autowired
    private final SkillRepository skillRepository;

    @Autowired
    private final SkillMapper skillMapper;

    private final UserService userService;

    public SkillServiceImp(SkillRepository skillRepository, SkillMapper skillMapper, UserService userService) {
        this.skillRepository = skillRepository;
        this.skillMapper = skillMapper;
        this.userService = userService;
    }

    public Page<SkillResponse> fetchAllSkill(Pageable pageable) {
        Page<Skill> skill = skillRepository.findAll(pageable);
        return skill.map(skillMapper::toSkillResponse);

    }

    public SkillResponse fetchSkillById(Long id) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Skill không tồn tại"));

        return skillMapper.toSkillResponse(skill);
    }

    public SkillResponse createSkill(SkillRequest request) {
        User user = userService.getCurrentUser();
        Skill skill = skillMapper.toSkill(request);
        skill.setUser(user);
        skillRepository.save(skill);
        return skillMapper.toSkillResponse(skill);
    }

    public SkillResponse updateSkill(Long id, SkillRequest request) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("khong có skill id này"));
        skillMapper.updateSkillFromRequest(skill, request);
        skillRepository.save(skill);
        return skillMapper.toSkillResponse(skill);
    }

    public void deleteSkillById(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new NotFoundException("Skill không tồn tại");
        }
        skillRepository.deleteById(id);
    }
}
