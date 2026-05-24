package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Booking;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BookingDAO {

    // SAVE BOOKING
    public void saveBooking(
            Booking booking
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
                    booking
            );

            transaction.commit();

            System.out.println(
                    "\nBooking Saved Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Saving Booking"
            );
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
                    "\nBooking Not Found"
            );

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

            return null;
        }
    }

    // UPDATE BOOKING
    public void updateBooking(
            Booking booking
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
                    booking
            );

            transaction.commit();

            System.out.println(
                    "\nBooking Updated Successfully"
            );

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Booking"
            );
        }
    }

    // DELETE BOOKING
    public void deleteBooking(
            int bookingId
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

            Booking booking =
                    session.get(
                            Booking.class,
                            bookingId
                    );

            if (booking != null) {

                session.remove(
                        booking
                );

                System.out.println(
                        "\nBooking Deleted Successfully"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Booking"
            );
        }
    }
}