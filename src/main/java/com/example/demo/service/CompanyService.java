package com.example.demo.service;

import com.example.demo.model.CompanyDTO;

import java.util.List;
import java.util.Optional;

public interface CompanyService {
    List<CompanyDTO> getAllCompany();
    Optional<CompanyDTO> getCompanyById(Long id);
    CompanyDTO saveCompany(CompanyDTO CompanyDTO);
    CompanyDTO updateCompany(Long id, CompanyDTO CompanyDTO);
    void deleteCompany(Long id);
}