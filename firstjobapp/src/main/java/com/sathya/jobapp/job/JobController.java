package com.sathya.jobapp.job;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // GET all jobs
    @GetMapping
    public ResponseEntity<List<Job>> findAll() {
        List<Job> jobs = jobService.findAll();
        return new ResponseEntity<>(jobs, HttpStatus.OK);
    }

    // GET job by id
    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobById(@PathVariable Long id) {

        Job job = jobService.getJobById(id);

        if (job != null) {
            return new ResponseEntity<>(job, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // POST create job
    @PostMapping
    public ResponseEntity<String> createJob(@RequestBody Job job) {
        jobService.createJob(job);
        return new ResponseEntity<>("Job created successfully", HttpStatus.CREATED);
    }

    // DELETE job
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJobById(@PathVariable Long id) {

        Job job = jobService.getJobById(id);

        if (job != null) {
            jobService.deleteJobById(id);
            return new ResponseEntity<>("Job deleted successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PUT (FULL UPDATE)
    @PutMapping("/{id}")
    public ResponseEntity<String> updateJob(
            @PathVariable Long id,
            @RequestBody Job updatedJob) {

        Job job = jobService.getJobById(id);

        if (job != null) {

            job.setTitle(updatedJob.getTitle());
            job.setDescription(updatedJob.getDescription());
            job.setMinSalary(updatedJob.getMinSalary());
            job.setMaxSalary(updatedJob.getMaxSalary());
            job.setLocation(updatedJob.getLocation());

            jobService.updateJob(job);

            return new ResponseEntity<>("Job updated successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // PATCH (PARTIAL UPDATE)
    @PatchMapping("/{id}")
    public ResponseEntity<String> partialUpdateJob(
            @PathVariable Long id,
            @RequestBody Job updatedJob) {

        Job job = jobService.getJobById(id);

        if (job != null) {

            if (updatedJob.getTitle() != null)
                job.setTitle(updatedJob.getTitle());

            if (updatedJob.getDescription() != null)
                job.setDescription(updatedJob.getDescription());

            if (updatedJob.getMinSalary() != null)
                job.setMinSalary(updatedJob.getMinSalary());

            if (updatedJob.getMaxSalary() != null)
                job.setMaxSalary(updatedJob.getMaxSalary());

            if (updatedJob.getLocation() != null)
                job.setLocation(updatedJob.getLocation());

            jobService.updateJob(job);

            return new ResponseEntity<>("Job partially updated successfully", HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<List<Job>> createJobs(@RequestBody List<Job> jobs) {
        List<Job> saved = jobService.saveAllJobs(jobs);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    @GetMapping("/paged")
    public ResponseEntity<Page<Job>> getJobsPaged(
            @RequestParam int page,
            @RequestParam int size) {

        return ResponseEntity.ok(jobService.getJobsPaginated(page, size));
    }
}