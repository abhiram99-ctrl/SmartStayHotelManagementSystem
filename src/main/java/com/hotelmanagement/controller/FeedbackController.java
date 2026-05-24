package com.hotelmanagement.controller;

import com.hotelmanagement.entity.Feedback;
import com.hotelmanagement.service.FeedbackService;

public class FeedbackController {

    private final FeedbackService feedbackService =
            new FeedbackService();

    // SUBMIT FEEDBACK
    public void submitFeedback(
            Feedback feedback
    ) {

        feedbackService.submitFeedback(
                feedback
        );
    }

    // VIEW FEEDBACKS
    public void viewFeedbacks() {

        feedbackService.viewFeedbacks();
    }

    // DELETE FEEDBACK
    public void deleteFeedback(
            int feedbackId
    ) {

        feedbackService.deleteFeedback(
                feedbackId
        );
    }
}