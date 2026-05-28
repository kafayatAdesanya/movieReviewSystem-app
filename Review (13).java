package com.sose.sose_lab_4_hibernate.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sose.sose_lab_4_hibernate.models.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

    // GET (/id/{movie_id}) - all reviews for a movie
    List<Review> findByMovieId(int movieId);
}