package com.example.demo.service;

import com.example.demo.model.EmployeeSkillDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeSkillService {

    List<EmployeeSkillDTO> getAll();

    Optional<EmployeeSkillDTO> getById(Long id);

    EmployeeSkillDTO assignSkill(Long employeeId, Long skillId);

    void removeSkill(Long id);

    List<EmployeeSkillDTO> getSkillsByEmployee(Long employeeId);

    List<EmployeeSkillDTO> getEmployeesBySkill(Long skillId);
}
