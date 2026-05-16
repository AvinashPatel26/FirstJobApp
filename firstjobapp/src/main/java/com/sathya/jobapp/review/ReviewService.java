package com.sathya.jobapp.review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    Review getReview(Long companyId, Long reviewId);

    void addReview(Long companyId, Review review);

    void updateReview(Long companyId, Long reviewId, Review review);

    void deleteReview(Long companyId, Long reviewId);
}