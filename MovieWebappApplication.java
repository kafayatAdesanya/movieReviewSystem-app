package com.sose.sose_lab_4_hibernate.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sose.sose_lab_4_hibernate.models.Review;
import com.sose.sose_lab_4_hibernate.repos.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repo;

    // GET (/id/{movie_id}) - return all reviews for a movie.
    public List<Review> getReviewsByMovieId(int movieId) {
        return repo.findByMovieId(movieId);
    }

    // Optional: get a single review by its id
    public Optional<Review> getReviewById(int id) {
        return repo.findById(id);
    }

    // POST – Add new review to database.
    public boolean addNewReview(Review review) {
        try {
            repo.save(review);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // PUT – update existing review in database.
    public boolean updateReview(Review rev) {
        try {
            Optional<Review> existing = repo.findById(rev.getId());
            if (existing.isPresent()) {

                existing.get().setUserId(rev.getUserId());
                existing.get().setMovieId(rev.getMovieId());
                existing.get().setReviewText(rev.getReviewText());

                repo.save(existing.get());

                System.out.println("updated: " + existing.toString());
                return true;
            } else {
                System.out.println("Error id " + rev.getId() + " not found !!");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE – delete existing review from database.
    public boolean deleteReview(int id) {
        try {
            repo.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}