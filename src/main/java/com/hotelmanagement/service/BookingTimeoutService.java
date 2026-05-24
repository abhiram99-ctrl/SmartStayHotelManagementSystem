package com.hotelmanagement.service;

public class BookingTimeoutService {

    // START BOOKING TIMER
    public void startTimeout() {

        try {

            System.out.println(
                    "\nBooking Timer Started"
            );

            // 1 MINUTE TIMER
            Thread.sleep(
                    1 * 60 * 1000
            );

            System.out.println(
                    "\nBooking Session Expired"
            );

        } catch (InterruptedException e) {

            System.out.println(
                    "\nTimer Interrupted"
            );
        }
    }
}