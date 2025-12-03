package com.example.demo.service;


import com.example.demo.model.Employee;
import com.example.demo.model.Company;
import com.example.demo.model.EmployeeDTO;
import com.example.demo.model.EmployeeSkill;
import com.example.demo.repository.CompanyRepository;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.EmployeeSkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final CompanyRepository companyRepository;
    private final EmployeeSkillRepository employeeSkillRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, CompanyRepository companyRepository, EmployeeSkillRepository employeeSkillRepository) {
        this.employeeRepository = employeeRepository;
        this.companyRepository = companyRepository;
        this.employeeSkillRepository = employeeSkillRepository;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getEmployeesBySkillName(String skillName){
        List<EmployeeSkill> relations = employeeSkillRepository.findBySkill_Name(skillName);

        return relations.stream()
                .map(rel -> convertToDTO(rel.getEmployee()))
                .collect(Collectors.toList());
    }


    @Override
    public Optional<EmployeeDTO> getEmployeeById(Long id) {
        return employeeRepository.findById(id).map(this::convertToDTO);
    }

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        Employee employee = convertToEntity(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDTO(savedEmployee);
    }

    @Override
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee employee = employeeRepository.findById(id).orElseThrow();
        employee.setFirstName(employeeDTO.firstName());
        employee.setLastName(employeeDTO.lastName());
        employee.setEmail(employeeDTO.email());
        String companyName = employeeDTO.companyName();
        Company company = companyRepository.findByName(companyName).orElseThrow();
        employee.setCompany(company);
        Employee updatedEmployee = employeeRepository.save(employee);
        return convertToDTO(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Conversion methods between DTO and Entity
    private EmployeeDTO convertToDTO(Employee employee) {
        String companyName = (employee.getCompany() != null)
                ? employee.getCompany().getName()
                : "None";
        return new EmployeeDTO(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail(), companyName);
    }

    private Employee convertToEntity(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        employee.setFirstName(employeeDTO.firstName());
        employee.setLastName(employeeDTO.lastName());
        employee.setEmail(employeeDTO.email());
        Optional<Company> c = companyRepository.findByName(employeeDTO.companyName());
        employee.setCompany(c.orElse(null));
        return employee;
    }
}