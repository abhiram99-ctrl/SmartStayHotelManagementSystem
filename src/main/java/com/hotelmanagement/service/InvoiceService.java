package com.hotelmanagement.service;

import com.hotelmanagement.entity.Booking;
import com.hotelmanagement.entity.Payment;

public class InvoiceService {

    // GENERATE INVOICE
    public void generateInvoice(
            Booking booking,
            Payment payment
    ) {

        System.out.println(
                "\n===== HOTEL INVOICE ====="
        );

        System.out.println(
                "Booking ID : "
                        + booking.getBookingId()
        );

        System.out.println(
                "Room Number : "
                        + booking.getRoomNumber()
        );

        System.out.println(
                "Customer : "
                        + booking.getCustomerName()
        );

        System.out.println(
                "Amount Paid : ₹"
                        + payment.getAmount()
        );

        System.out.println(
                "Payment Status : "
                        + payment.getPaymentStatus()
        );

        System.out.println(
                "\nInvoice Generated Successfully"
        );
    }
}