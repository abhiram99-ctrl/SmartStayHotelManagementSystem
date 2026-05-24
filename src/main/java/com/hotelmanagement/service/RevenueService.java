package com.hotelmanagement.service;

import com.hotelmanagement.DAO.PaymentDAO;
import com.hotelmanagement.entity.Payment;

import java.util.List;

public class RevenueService {

    private final PaymentDAO paymentDAO =
            new PaymentDAO();

    // GENERATE REVENUE REPORT
    public void generateRevenueReport() {

        List<Payment> payments =
                paymentDAO.getAllPayments();

        // NO PAYMENTS
        if (payments == null
                || payments.isEmpty()) {

            System.out.println(
                    "\nNo Payments Found"
            );

            return;
        }

        double totalRevenue =
                0;

        System.out.println(
                "\n===== REVENUE REPORT ====="
        );

        for (Payment payment : payments) {

            System.out.println(
                    "\nPayment ID : "
                            + payment.getPaymentId()
            );

            System.out.println(
                    "Booking ID : "
                            + payment.getBookingId()
            );

            System.out.println(
                    "Amount : ₹"
                            + payment.getAmount()
            );

            System.out.println(
                    "Payment Method : "
                            + payment.getPaymentMethod()
            );

            System.out.println(
                    "Payment Status : "
                            + payment.getPaymentStatus()
            );

            totalRevenue +=
                    payment.getAmount();
        }

        System.out.println(
                "\n=============================="
        );

        System.out.println(
                "TOTAL HOTEL REVENUE : ₹"
                        + totalRevenue
        );

        System.out.println(
                "=============================="
        );
    }
}