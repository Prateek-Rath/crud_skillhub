package com.example.demo.controller;

import com.example.demo.model.EmployeeSkillDTO;
import com.example.demo.service.EmployeeSkillService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employee-skills")
public class EmployeeSkillController {

    private final EmployeeSkillService employeeSkillService;

    public EmployeeSkillController(EmployeeSkillService employeeSkillService) {
        this.employeeSkillService = employeeSkillService;
    }

    // ------------------------------
    // GET ALL
    // ------------------------------
    @GetMapping
    public List<EmployeeSkillDTO> getAllEmployeeSkills() {
        return employeeSkillService.getAll();
    }

    // ------------------------------
    // GET BY ID
    // ------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeSkillDTO> getEmployeeSkillById(@PathVariable Long id) {
        Optional<EmployeeSkillDTO> es = employeeSkillService.getById(id);
        return es.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ------------------------------
    // ASSIGN SKILL TO EMPLOYEE
    // ------------------------------
    @PostMapping
    public EmployeeSkillDTO assignSkill(
            @RequestBody EmployeeSkillDTO employeeSkillDTO) {

        return employeeSkillService.assignSkill(employeeSkillDTO.employeeId(), employeeSkillDTO.skillId());
    }

    // ------------------------------
    // DELETE RELATION
    // ------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeSkill(@PathVariable Long id) {
        employeeSkillService.removeSkill(id);
        return ResponseEntity.noContent().build();
    }

    // ------------------------------
    // LIST SKILLS FOR A GIVEN EMPLOYEE
    // ------------------------------
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSkillDTO> getSkillsForEmployee(@PathVariable Long employeeId) {
        return employeeSkillService.getSkillsByEmployee(employeeId);
    }

    // ------------------------------
    // LIST EMPLOYEES WITH A GIVEN SKILL
    // ------------------------------
    @GetMapping("/skill/{skillId}")
    public List<EmployeeSkillDTO> getEmployeesForSkill(@PathVariable Long skillId) {
        return employeeSkillService.getEmployeesBySkill(skillId);
    }
}
