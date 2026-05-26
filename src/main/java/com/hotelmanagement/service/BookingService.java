package com.hotelmanagement.service;

import com.hotelmanagement.DAO.BookingDAO;
import com.hotelmanagement.DAO.RoomDAO;

import com.hotelmanagement.entity.Booking;
import com.hotelmanagement.entity.Room;

public class BookingService {

    private final BookingDAO bookingDAO =
            new BookingDAO();

    private final RoomDAO roomDAO =
            new RoomDAO();

    // BOOK ROOM
    public void bookRoom(
            Booking booking
    ) {

        try {

            // CHECK ROOM EXISTS
            Room room =
                    roomDAO.getRoomByNumber(
                            booking.getRoomNumber()
                    );

            // ROOM NOT FOUND
            if (room == null) {

                System.out.println(
                        "\nRoom Not Found"
                );

                return;
            }

            // ROOM ALREADY BOOKED
            if (!room.isAvailable()) {

                System.out.println(
                        "\nRoom Already Booked"
                );

                return;
            }

            // SAVE BOOKING
            bookingDAO.saveBooking(
                    booking
            );

            // UPDATE ROOM AVAILABILITY
            roomDAO.updateRoomAvailability(

                    booking.getRoomNumber(),

                    false
            );

            System.out.println(
                    "\nRoom Booked Successfully"
            );

            // SEND EMAIL
            EmailService emailService =
                    new EmailService();

            emailService.sendEmail(

                    booking.getCustomerEmail(),

                    "SmartStay Hotel Booking Confirmation",

                    "Dear "
                            + booking.getCustomerName()

                            + ",\n\n"

                            + "Your Room "
                            + booking.getRoomNumber()

                            + " has been booked successfully."

                            + "\n\nEnjoy your stay at SmartStay Hotel."
            );

            // SMS SIMULATION
            System.out.println(
                    "\n===== SMS SENT ====="
            );

            System.out.println(
                    "Phone Number : "
                            + booking.getPhoneNumber()
            );

            System.out.println(
                    "Message : Room "
                            + booking.getRoomNumber()

                            + " booked successfully."
            );

            System.out.println(
                    "\nBooking Process Completed Successfully"
            );

        } catch (Exception e) {

            System.out.println(
                    "\nBooking Failed"
            );

            e.printStackTrace();
        }
    }

    // VIEW BOOKINGS
    public void viewBookings() {

        bookingDAO.getAllBookings()
                .forEach(

                        booking -> {

                            System.out.println(
                                    "\nBooking ID : "
                                            + booking.getBookingId()
                            );

                            System.out.println(
                                    "Customer Name : "
                                            + booking.getCustomerName()
                            );

                            System.out.println(
                                    "Room Number : "
                                            + booking.getRoomNumber()
                            );

                            System.out.println(
                                    "Status : "
                                            + booking.getStatus()
                            );
                        }
                );
    }

    // CANCEL BOOKING
    public void cancelBooking(
            int bookingId
    ) {

        // CHECK BOOKING EXISTS
        Booking booking =
                bookingDAO.getBookingById(
                        bookingId
                );

        // NO BOOKING FOUND
        if (booking == null) {

            System.out.println(
                    "\nNo Booking Found"
            );

            return;
        }

        // DELETE BOOKING
        bookingDAO.deleteBooking(
                bookingId
        );

        // MAKE ROOM AVAILABLE AGAIN
        roomDAO.updateRoomAvailability(

                booking.getRoomNumber(),

                true
        );

        System.out.println(
                "\nBooking Cancelled Successfully"
        );
    }
}