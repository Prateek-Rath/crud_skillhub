package com.example.demo.service;

import com.example.demo.model.Employee;
import com.example.demo.model.EmployeeSkill;
import com.example.demo.model.EmployeeSkillDTO;
import com.example.demo.model.Skill;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.EmployeeSkillRepository;
import com.example.demo.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeSkillServiceImpl implements EmployeeSkillService {

    private final EmployeeSkillRepository employeeSkillRepository;
    private final EmployeeRepository employeeRepository;
    private final SkillRepository skillRepository;

    public EmployeeSkillServiceImpl(
            EmployeeSkillRepository employeeSkillRepository,
            EmployeeRepository employeeRepository,
            SkillRepository skillRepository
    ) {
        this.employeeSkillRepository = employeeSkillRepository;
        this.employeeRepository = employeeRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<EmployeeSkillDTO> getAll() {
        return employeeSkillRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EmployeeSkillDTO> getById(Long id) {
        return employeeSkillRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    public EmployeeSkillDTO assignSkill(Long employeeId, Long skillId) {

        // Avoid duplicates
        if (employeeSkillRepository.existsByEmployeeIdAndSkillId(employeeId, skillId)) {
            throw new IllegalStateException("This employee already has this skill");
        }

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

        Skill skill = skillRepository.findById(skillId)
                .orElseThrow(() -> new IllegalArgumentException("Skill not found"));

        EmployeeSkill employeeSkill = new EmployeeSkill();
        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);

        EmployeeSkill saved = employeeSkillRepository.save(employeeSkill);

        return convertToDTO(saved);
    }

    @Override
    public void removeSkill(Long id) {
        employeeSkillRepository.deleteById(id);
    }

    @Override
    public List<EmployeeSkillDTO> getSkillsByEmployee(Long employeeId) {
        return employeeSkillRepository.findByEmployeeId(employeeId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeSkillDTO> getEmployeesBySkill(Long skillId) {
        return employeeSkillRepository.findBySkillId(skillId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // -------------------------
    // Mapping Helper
    // -------------------------
    private EmployeeSkillDTO convertToDTO(EmployeeSkill es) {
        return new EmployeeSkillDTO(
                es.getId(),
                es.getEmployee().getId(),
                es.getEmployee().getFirstName() + es.getEmployee().getLastName(),
                es.getSkill().getId(),
                es.getSkill().getName()
        );
    }
}


//public record EmployeeSkillDTO(
//        Long id,
//        Long employeeId,
//        String employeeName,
//        Long skillId,
//        String skillName
//) {}