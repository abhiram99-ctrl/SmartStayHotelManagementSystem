package com.hotelmanagement.controller;

import com.hotelmanagement.entity.Booking;
import com.hotelmanagement.service.BookingService;

public class BookingController {

    private final BookingService bookingService =
            new BookingService();

    // BOOK ROOM
    public void bookRoom(
            Booking booking
    ) {

        bookingService.bookRoom(
                booking
        );
    }

    // VIEW BOOKINGS
    public void viewBookings() {

        bookingService.viewBookings();
    }

    // CANCEL BOOKING
    public void cancelBooking(
            int bookingId
    ) {

        bookingService.cancelBooking(
                bookingId
        );
    }
}