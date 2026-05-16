package com.sathya.jobapp.review;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/companies/{companyId}/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // GET all reviews for a company
    @GetMapping
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyId) {
        return new ResponseEntity<>(
                reviewService.getAllReviews(companyId),
                HttpStatus.OK
        );
    }

    // GET single review
    @GetMapping("/{reviewId}")
    public ResponseEntity<Review> getReview(
            @PathVariable Long companyId,
            @PathVariable Long reviewId) {

        Review review = reviewService.getReview(companyId, reviewId);

        if (review != null) {
            return new ResponseEntity<>(review, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // CREATE review
    @PostMapping
    public ResponseEntity<String> addReview(
            @PathVariable Long companyId,
            @RequestBody Review review) {

        reviewService.addReview(companyId, review);

        return new ResponseEntity<>("Review added successfully", HttpStatus.CREATED);
    }

    // UPDATE review
    @PutMapping("/{reviewId}")
    public ResponseEntity<String> updateReview(
            @PathVariable Long companyId,
            @PathVariable Long reviewId,
            @RequestBody Review review) {

        reviewService.updateReview(companyId, reviewId, review);

        return new ResponseEntity<>("Review updated successfully", HttpStatus.OK);
    }

    // DELETE review
    @DeleteMapping("/{reviewId}")
    public ResponseEntity<String> deleteReview(
            @PathVariable Long companyId,
            @PathVariable Long reviewId) {

        reviewService.deleteReview(companyId, reviewId);

        return new ResponseEntity<>("Review deleted successfully", HttpStatus.OK);
    }
}