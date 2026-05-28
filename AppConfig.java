package com.sose.sose_lab_4_hibernate.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sose.sose_lab_4_hibernate.models.Review;
import com.sose.sose_lab_4_hibernate.services.ReviewService;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService service;

    // GET (/id/{movie_id}) - return all reviews for a movie.
    @GetMapping("/id/{movieId}")
    public List<Review> getReviewsByMovieId(@PathVariable int movieId) {
        return service.getReviewsByMovieId(movieId);
    }

    // POST – Add new review to database.
    @PostMapping
    public boolean addNewReview(@RequestBody Review review) {
    	System.out.println(review.getReviewText());
        return service.addNewReview(review);
    }

    // PUT – update existing review in database.
    @PutMapping
    public boolean updateReview(@RequestBody Review review) {
        return service.updateReview(review);
    }

    // DELETE – delete existing review from database.
    @DeleteMapping("/{id}")
    public boolean deleteReview(@PathVariable int id) {
        return service.deleteReview(id);
    }
}

