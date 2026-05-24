package com.hotelmanagement.thread;

public class BookingTimeoutThread extends Thread {

    @Override
    public void run() {

        try {

            System.out.println(
                    "\nBooking Timeout Started"
            );

            // 1 MINUTE
            Thread.sleep(
                    1 * 60 * 1000
            );

            System.out.println(
                    "\nBooking Session Expired"
            );

        } catch (InterruptedException e) {

            System.out.println(
                    "\nTimeout Interrupted"
            );
        }
    }
}