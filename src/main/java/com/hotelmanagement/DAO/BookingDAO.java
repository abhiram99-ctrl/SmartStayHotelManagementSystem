package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Booking;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // SAVE BOOKING
    public void saveBooking(
            Booking booking
    ) {

        Transaction transaction = null;

        // VALIDATION
        if (booking == null) {

            System.out.println(
                    "\nInvalid Booking Data"
            );

            return;
        }

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.persist(
                    booking
            );

            transaction.commit();

            System.out.println(
                    "\nBooking Saved Successfully"
            );

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Booking"
            );

            e.printStackTrace();
        }
    }

    // GET BOOKING BY ID
    public Booking getBookingById(
            int bookingId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    Booking.class,
                    bookingId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Booking"
            );

            e.printStackTrace();

            return null;
        }
    }

    // VIEW ALL BOOKINGS
    public List<Booking> getAllBookings() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM Booking",
                    Booking.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Bookings"
            );

            e.printStackTrace();

            return new ArrayList<>();
        }
    }

    // UPDATE BOOKING
    public void updateBooking(
            Booking booking
    ) {

        Transaction transaction = null;

        // VALIDATION
        if (booking == null) {

            System.out.println(
                    "\nInvalid Booking Data"
            );

            return;
        }

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.merge(
                    booking
            );

            transaction.commit();

            System.out.println(
                    "\nBooking Updated Successfully"
            );

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Booking"
            );

            e.printStackTrace();
        }
    }

    // DELETE BOOKING
    public void deleteBooking(
            int bookingId
    ) {

        Transaction transaction = null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            Booking booking =
                    session.get(
                            Booking.class,
                            bookingId
                    );

            // BOOKING FOUND
            if (booking != null) {

                session.remove(
                        booking
                );

                System.out.println(
                        "\nBooking Deleted Successfully"
                );

            } else {

                System.out.println(
                        "\nBooking Not Found"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Booking"
            );

            e.printStackTrace();
        }
    }
}