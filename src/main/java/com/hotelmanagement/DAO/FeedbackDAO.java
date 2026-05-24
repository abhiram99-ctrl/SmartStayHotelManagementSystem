package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Feedback;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class FeedbackDAO {

    // SAVE FEEDBACK
    public void saveFeedback(
            Feedback feedback
    ) {

        Transaction transaction =
                null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.persist(
                    feedback
            );

            transaction.commit();

            System.out.println(
                    "\nFeedback Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Feedback"
            );

            e.printStackTrace();
        }
    }

    // VIEW ALL FEEDBACKS
    public List<Feedback> getAllFeedbacks() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM Feedback",
                    Feedback.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Feedbacks"
            );

            e.printStackTrace();

            return null;
        }
    }

    // GET FEEDBACK BY ID
    public Feedback getFeedbackById(
            int feedbackId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    Feedback.class,
                    feedbackId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nFeedback Not Found"
            );

            return null;
        }
    }

    // DELETE FEEDBACK
    public void deleteFeedback(
            int feedbackId
    ) {

        Transaction transaction =
                null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            Feedback feedback =
                    session.get(
                            Feedback.class,
                            feedbackId
                    );

            if (feedback != null) {

                session.remove(
                        feedback
                );

                System.out.println(
                        "\nFeedback Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Feedback"
            );

            e.printStackTrace();
        }
    }
}