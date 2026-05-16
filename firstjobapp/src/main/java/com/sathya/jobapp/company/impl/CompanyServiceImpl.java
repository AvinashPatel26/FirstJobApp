package com.sathya.jobapp.company.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sathya.jobapp.company.Company;
import com.sathya.jobapp.company.CompanyRepository;
import com.sathya.jobapp.company.CompanyService;
import com.sathya.jobapp.company.dto.CompanyBulkRequest;
import com.sathya.jobapp.job.Job;
import com.sathya.jobapp.review.Review;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    @Override
    public Company getCompanyById(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    @Override
    public void createCompany(Company company) {
        companyRepository.save(company);
    }

    @Override
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    @Override
    public void updateCompany(Company company) {
        companyRepository.save(company);
    }
    @Override
    public List<Company> saveAllCompanies(List<Company> companies) {
        return companyRepository.saveAll(companies);
    }
    @Override
    public Company createCompanyWithJobsAndReviews(CompanyBulkRequest request) {

        Company company = new Company();
        company.setName(request.getName());
        company.setDescription(request.getDescription());

        // attach jobs
        if (request.getJobs() != null) {
            for (Job job : request.getJobs()) {
                job.setCompany(company);
            }
            company.setJobs(request.getJobs());
        }

        // attach reviews
        if (request.getReviews() != null) {
            for (Review review : request.getReviews()) {
                review.setCompany(company);
            }
        }

        return companyRepository.save(company);
    }
}