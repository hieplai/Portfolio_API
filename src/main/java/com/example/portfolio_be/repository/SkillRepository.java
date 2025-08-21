package com.example.portfolio_be.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.portfolio_be.domain.Skill;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {

}
