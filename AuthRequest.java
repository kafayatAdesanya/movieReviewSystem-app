package com.sose.sose_lab_4_hibernate.models;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "reviews")   
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id")
    @JsonProperty("id")
    private Integer id;   

    @Column(name = "user_id")
    @JsonProperty("user_id")
    private int userId;

    @Column(name = "movie_id")
    @JsonProperty("movie_id")
    private int movieId;

    @Column(name = "review_text")
    @JsonProperty("review_text")
    private String reviewText;

    
    public Review() {}

    
    public Review(int userId, int movieId, String reviewText) {
        this.userId = userId;
        this.movieId = movieId;
        this.reviewText = reviewText;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMovieId() {
        return movieId;
    }
    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getReviewText() {
        return reviewText;
    }
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }
}