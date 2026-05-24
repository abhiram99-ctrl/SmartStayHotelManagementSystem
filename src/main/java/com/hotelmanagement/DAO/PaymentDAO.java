package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Payment;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class PaymentDAO {

    // SAVE PAYMENT
    public void savePayment(
            Payment payment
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
                    payment
            );

            transaction.commit();

            System.out.println(
                    "\nPayment Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Payment"
            );
        }
    }

    // GET PAYMENT BY ID
    public Payment getPaymentById(
            int paymentId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    Payment.class,
                    paymentId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nPayment Not Found"
            );

            return null;
        }
    }

    // VIEW ALL PAYMENTS
    public List<Payment> getAllPayments() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM Payment",
                    Payment.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Payments"
            );

            return null;
        }
    }

    // UPDATE PAYMENT
    public void updatePayment(
            Payment payment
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

            session.merge(
                    payment
            );

            transaction.commit();

            System.out.println(
                    "\nPayment Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Payment"
            );
        }
    }

    // DELETE PAYMENT
    public void deletePayment(
            int paymentId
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

            Payment payment =
                    session.get(
                            Payment.class,
                            paymentId
                    );

            if (payment != null) {

                session.remove(
                        payment
                );

                System.out.println(
                        "\nPayment Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Payment"
            );
        }
    }
}