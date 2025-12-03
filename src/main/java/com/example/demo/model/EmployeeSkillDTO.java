package com.example.demo.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


public record EmployeeSkillDTO(
        Long id,
        Long employeeId,
        String employeeName,
        Long skillId,
        String skillName
) {}