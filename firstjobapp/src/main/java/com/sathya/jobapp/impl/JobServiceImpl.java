package com.sathya.jobapp.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.sathya.jobapp.job.Job;
import com.sathya.jobapp.job.JobRepository;
import com.sathya.jobapp.job.JobService;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {
        jobRepository.save(job);
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteJobById(Long id) {
        jobRepository.deleteById(id);
    }

    @Override
    public void updateJob(Job updatedJob) {
        jobRepository.save(updatedJob);
    }

    @Override
    public List<Job> saveAllJobs(List<Job> jobs) {
        return jobRepository.saveAll(jobs);
    }

    @Override
    public Page<Job> getJobsPaginated(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return jobRepository.findAll(pageable);
    }
}