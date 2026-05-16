package com.sathya.jobapp.company.dto;

import java.util.List;

import com.sathya.jobapp.job.Job;
import com.sathya.jobapp.review.Review;

public class CompanyBulkRequest {

    private String name;
    private String description;

    private List<Job> jobs;
    private List<Review> reviews;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public List<Job> getJobs() {
		return jobs;
	}
	public void setJobs(List<Job> jobs) {
		this.jobs = jobs;
	}
	public List<Review> getReviews() {
		return reviews;
	}
	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}


    
}