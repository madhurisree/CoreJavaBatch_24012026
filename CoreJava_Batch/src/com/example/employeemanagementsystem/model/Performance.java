package com.example.employeemanagementsystem.model;

import com.example.employeemanagementsystem.util.ValidationUtil;

/**
 * Performance model class - Demonstrates Encapsulation
 * Represents employee performance metrics
 */
public class Performance {

    // Performance rating scale: 1-5
    private int rating;           // 1 to 5
    private String review;        // Performance review comments
    private String ratingDate;    // Last rating date
    private String ratedBy;       // Manager who rated

    // Constructor
    public Performance(int rating, String review, String ratingDate, String ratedBy) {
        setRating(rating);
        setReview(review);
        setRatingDate(ratingDate);
        setRatedBy(ratedBy);
    }

    // Getters and Setters with validation

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        ValidationUtil.validateNotEmpty(review, "Review");
        this.review = review;
    }

    public String getRatingDate() {
        return ratingDate;
    }

    public void setRatingDate(String ratingDate) {
        ValidationUtil.validateNotEmpty(ratingDate, "Rating Date");
        this.ratingDate = ratingDate;
    }

    public String getRatedBy() {
        return ratedBy;
    }

    public void setRatedBy(String ratedBy) {
        ValidationUtil.validateNotEmpty(ratedBy, "Rated By");
        this.ratedBy = ratedBy;
    }

    /**
     * Get performance description based on rating
     * @return Performance description
     */
    public String getPerformanceDescription() {
        switch(rating) {
            case 1: return "Poor";
            case 2: return "Fair";
            case 3: return "Good";
            case 4: return "Very Good";
            case 5: return "Excellent";
            default: return "Unknown";
        }
    }

    @Override
    public String toString() {
        return "Performance{" +
                "rating=" + rating + " (" + getPerformanceDescription() + ")" +
                ", review='" + review + '\'' +
                ", ratingDate='" + ratingDate + '\'' +
                ", ratedBy='" + ratedBy + '\'' +
                '}';
    }
}

