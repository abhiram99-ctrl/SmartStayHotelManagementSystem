package com.hotelmanagement.DTO;

public class FeedbackDTO {

    private int feedbackId;

    private String customerName;

    private String comments;

    private int rating;

    // GETTERS

    public int getFeedbackId() {
        return feedbackId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getComments() {
        return comments;
    }

    public int getRating() {
        return rating;
    }

    // SETTERS

    public void setFeedbackId(int feedbackId) {
        this.feedbackId = feedbackId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}