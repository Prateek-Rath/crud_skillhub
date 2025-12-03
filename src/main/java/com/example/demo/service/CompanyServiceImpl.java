package com.example.demo.service;


import com.example.demo.model.Company;
import com.example.demo.model.CompanyDTO;
import com.example.demo.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository CompanyRepository;

    public CompanyServiceImpl(CompanyRepository CompanyRepository) {
        this.CompanyRepository = CompanyRepository;
    }

    @Override
    public List<CompanyDTO> getAllCompany() {
        return CompanyRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CompanyDTO> getCompanyById(Long id) {
        return CompanyRepository.findById(id).map(this::convertToDTO);
    }

    @Override
    public CompanyDTO saveCompany(CompanyDTO CompanyDTO) {
        Company company = convertToEntity(CompanyDTO);
        Company savedcompany = CompanyRepository.save(company);
        return convertToDTO(savedcompany);
    }

    @Override
    public CompanyDTO updateCompany(Long id, CompanyDTO CompanyDTO) {
        Company company = CompanyRepository.findById(id).orElseThrow();
        company.setName(CompanyDTO.name());
        company.setEmail(CompanyDTO.email());
        Company updatedcompany = CompanyRepository.save(company);
        return convertToDTO(updatedcompany);
    }

    @Override
    public void deleteCompany(Long id) {
        CompanyRepository.deleteById(id);
    }

    // Conversion methods between DTO and Entity
    private CompanyDTO convertToDTO(Company company) {
        return new CompanyDTO(company.getId(), company.getName(), company.getEmail());
    }

    private Company convertToEntity(CompanyDTO CompanyDTO) {
        Company company = new Company();
        company.setName(CompanyDTO.name());
        company.setEmail(CompanyDTO.email());
        return company;
    }
}