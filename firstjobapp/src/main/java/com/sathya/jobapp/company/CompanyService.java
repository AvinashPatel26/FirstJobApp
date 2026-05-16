package com.sathya.jobapp.company;

import java.util.List;

import com.sathya.jobapp.company.dto.CompanyBulkRequest;

public interface CompanyService {

    List<Company> getAllCompanies();

    Company getCompanyById(Long id);

    void createCompany(Company company);

    void deleteCompany(Long id);

    void updateCompany(Company company);
    
    List<Company> saveAllCompanies(List<Company> companies);
    
    Company createCompanyWithJobsAndReviews(CompanyBulkRequest request);
}