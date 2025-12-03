package com.example.demo.service;

import com.example.demo.model.SkillDTO;

import java.util.List;
import java.util.Optional;

public interface SkillService {
    List<SkillDTO> getAllSkills();
    Optional<SkillDTO> getSkillById(Long id);
    SkillDTO saveSkill(SkillDTO skillDTO);
    SkillDTO updateSkill(Long id, SkillDTO skillDTO);
    void deleteSkill(Long id);
}
