package com.example.demo.service;

import com.example.demo.model.Skill;
import com.example.demo.model.SkillDTO;
import com.example.demo.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    public SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SkillDTO> getSkillById(Long id) {
        return skillRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    public SkillDTO saveSkill(SkillDTO skillDTO) {
        Skill skill = convertToEntity(skillDTO);
        Skill saved = skillRepository.save(skill);
        return convertToDTO(saved);
    }

    @Override
    public SkillDTO updateSkill(Long id, SkillDTO skillDTO) {
        Skill skill = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found with id: " + id));

        skill.setName(skillDTO.name());

        // Handle default category
        skill.setCategory(skillDTO.category() != null ? skillDTO.category() : "");

        Skill updated = skillRepository.save(skill);
        return convertToDTO(updated);
    }

    @Override
    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    // Conversion methods
    private SkillDTO convertToDTO(Skill skill) {
        return new SkillDTO(
                skill.getId(),
                skill.getName(),
                skill.getCategory() != null ? skill.getCategory() : ""
        );
    }

    private Skill convertToEntity(SkillDTO skillDTO) {
        Skill skill = new Skill();
        skill.setName(skillDTO.name());
        skill.setCategory(skillDTO.category() != null ? skillDTO.category() : "");
        return skill;
    }
}
