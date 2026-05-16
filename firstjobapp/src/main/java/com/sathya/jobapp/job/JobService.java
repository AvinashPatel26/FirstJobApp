package com.sathya.jobapp.job;

import java.util.List;

import org.springframework.data.domain.Page;

public interface JobService {
List<Job>findAll();
void createJob(Job job);
Job getJobById(Long id);
void deleteJobById(Long id);
void updateJob(Job job);
List<Job> saveAllJobs(List<Job> jobs);
Page<Job> getJobsPaginated(int page, int size);
} 


