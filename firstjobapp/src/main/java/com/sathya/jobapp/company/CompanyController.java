package com.sathya.jobapp.company;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.jobapp.company.dto.CompanyBulkRequest;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    // GET all companies
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {

        List<Company> companies = companyService.getAllCompanies();

        return new ResponseEntity<>(companies, HttpStatus.OK);
    }

    // GET company by id
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable Long id) {

        Company company = companyService.getCompanyById(id);

        if (company != null) {
            return new ResponseEntity<>(company, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // POST create company
    @PostMapping
    public ResponseEntity<String> createCompany(@RequestBody Company company) {

        companyService.createCompany(company);

        return new ResponseEntity<>("Company created successfully", HttpStatus.CREATED);
    }

    // DELETE company
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCompany(@PathVariable Long id) {

        Company company = companyService.getCompanyById(id);

        if (company != null) {

            companyService.deleteCompany(id);

            return new ResponseEntity<>("Company deleted successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PUT update company
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCompany(
            @PathVariable Long id,
            @RequestBody Company updatedCompany) {

        Company company = companyService.getCompanyById(id);

        if (company != null) {

            company.setName(updatedCompany.getName());
            company.setDescription(updatedCompany.getDescription());
            company.setDescription(updatedCompany.getDescription());

            companyService.updateCompany(company);

            return new ResponseEntity<>("Company updated successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PATCH partial update
    @PatchMapping("/{id}")
    public ResponseEntity<String> partialUpdateCompany(
            @PathVariable Long id,
            @RequestBody Company updatedCompany) {

        Company company = companyService.getCompanyById(id);

        if (company != null) {

            if (updatedCompany.getName() != null)
                company.setName(updatedCompany.getName());

            if (updatedCompany.getDescription() != null)
                company.setDescription(updatedCompany.getDescription());

            if (updatedCompany.getDescription() != null)
                company.setDescription(updatedCompany.getDescription());

            companyService.updateCompany(company);

            return new ResponseEntity<>("Company partially updated successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<Company> createCompanyBulk(
            @RequestBody CompanyBulkRequest request) {

        Company saved = companyService.createCompanyWithJobsAndReviews(request);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
}