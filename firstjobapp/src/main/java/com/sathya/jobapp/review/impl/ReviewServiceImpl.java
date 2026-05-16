package com.sathya.jobapp.review.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sathya.jobapp.company.Company;
import com.sathya.jobapp.company.CompanyRepository;
import com.sathya.jobapp.review.Review;
import com.sathya.jobapp.review.ReviewRepository;
import com.sathya.jobapp.review.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CompanyRepository companyRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository,
                             CompanyRepository companyRepository) {
        this.reviewRepository = reviewRepository;
        this.companyRepository = companyRepository;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    @Override
    public Review getReview(Long companyId, Long reviewId) {
        return reviewRepository.findById(reviewId)
                .filter(r -> r.getCompany().getId().equals(companyId))
                .orElse(null);
    }

    @Override
    public void addReview(Long companyId, Review review) {

        Company company = companyRepository.findById(companyId)
                .orElse(null);

        if (company != null) {
            review.setCompany(company);
            reviewRepository.save(review);
        }
    }

    @Override
    public void updateReview(Long companyId, Long reviewId, Review updatedReview) {

        Review review = getReview(companyId, reviewId);

        if (review != null) {
            review.setTitle(updatedReview.getTitle());
            review.setDescription(updatedReview.getDescription());
            review.setRating(updatedReview.getRating());

            reviewRepository.save(review);
        }
    }

    @Override
    public void deleteReview(Long companyId, Long reviewId) {

        Review review = getReview(companyId, reviewId);

        if (review != null) {
            reviewRepository.delete(review);
        }
    }
}