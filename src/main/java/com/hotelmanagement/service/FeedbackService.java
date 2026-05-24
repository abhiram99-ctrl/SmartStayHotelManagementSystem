package com.hotelmanagement.service;

import com.hotelmanagement.DAO.FeedbackDAO;
import com.hotelmanagement.entity.Feedback;

import java.util.List;

public class FeedbackService {

    private final FeedbackDAO feedbackDAO =
            new FeedbackDAO();

    // SUBMIT FEEDBACK
    public void submitFeedback(
            Feedback feedback
    ) {

        feedbackDAO.saveFeedback(
                feedback
        );

        System.out.println(
                "\nThank You For Your Feedback"
        );
    }

    // VIEW ALL FEEDBACKS
    public void viewFeedbacks() {

        List<Feedback> feedbackList =
                feedbackDAO.getAllFeedbacks();

        // NO FEEDBACK
        if (feedbackList == null
                || feedbackList.isEmpty()) {

            System.out.println(
                    "\nNo Feedbacks Found"
            );

            return;
        }

        System.out.println(
                "\n===== CUSTOMER FEEDBACKS ====="
        );

        for (Feedback feedback : feedbackList) {

            System.out.println(
                    "\nFeedback ID : "
                            + feedback.getFeedbackId()
            );

            System.out.println(
                    "Customer Name : "
                            + feedback.getCustomerName()
            );

            System.out.println(
                    "Comments : "
                            + feedback.getComments()
            );

            System.out.println(
                    "Rating : "
                            + feedback.getRating()
            );
        }
    }

    // DELETE FEEDBACK
    public void deleteFeedback(
            int feedbackId
    ) {

        Feedback feedback =
                feedbackDAO.getFeedbackById(
                        feedbackId
                );

        // FEEDBACK NOT FOUND
        if (feedback == null) {

            System.out.println(
                    "\nFeedback Not Found"
            );

            return;
        }

        feedbackDAO.deleteFeedback(
                feedbackId
        );

        System.out.println(
                "\nFeedback Deleted Successfully"
        );
    }
}