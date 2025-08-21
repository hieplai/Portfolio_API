package com.example.portfolio_be.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.portfolio_be.controller.exception.NotFoundException;
import com.example.portfolio_be.domain.Experience;
import com.example.portfolio_be.domain.User;
import com.example.portfolio_be.dto.request.ExperienceRequest;
import com.example.portfolio_be.dto.response.ExperienceResponse;
import com.example.portfolio_be.mapper.ExperienceMapper;
import com.example.portfolio_be.repository.ExperienceRepository;
import com.example.portfolio_be.service.ExperienceService;
import com.example.portfolio_be.service.UserService;

@Service
public class ExperienceSeviceImp implements ExperienceService {

    @Autowired
    private final ExperienceRepository experienceRepository;
    @Autowired
    private final ExperienceMapper experienceMapper;

    private final UserService userService;

    public ExperienceSeviceImp(ExperienceRepository experienceRepository, ExperienceMapper experienceMapper,
            UserService userService) {
        this.experienceRepository = experienceRepository;
        this.experienceMapper = experienceMapper;
        this.userService = userService;
    }

    @Override
    public Page<ExperienceResponse> fetchAllExperience(Pageable pageable) {
        Page<Experience> page = experienceRepository.findAll(pageable);
        return page.map(experienceMapper::toExperienceResponse);
    }

    public ExperienceResponse fetchExperienceById(Long id) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Experience với id: " + id));

        return experienceMapper.toExperienceResponse(experience);

    }

    public ExperienceResponse updateExperience(Long id, ExperienceRequest experienceRequest) {
        Experience experience = experienceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Không tìm thấy Experience với id: " + id));
        experienceMapper.updateExperienceRequest(experience, experienceRequest);
        experienceRepository.save(experience);
        return experienceMapper.toExperienceResponse(experience);

    }

    public ExperienceResponse createExperience(ExperienceRequest experienceRequest) {
        User user = userService.getCurrentUser();

        Experience experience = new Experience();
        experience.setUser(user);
        experienceMapper.updateExperienceRequest(experience, experienceRequest);
        experienceRepository.save(experience);
        return experienceMapper.toExperienceResponse(experience);
    }

    public void deleteExperinceById(Long id) {
        if (!experienceRepository.existsById(id)) {
            throw new NotFoundException("không tồn tại experince này");
        }
        experienceRepository.deleteById(id);
    }

}
