package com.hotelmanagement.service;

import com.hotelmanagement.DAO.PaymentDAO;
import com.hotelmanagement.entity.Payment;

import java.util.List;

public class PaymentService {

    private final PaymentDAO paymentDAO =
            new PaymentDAO();

    private final AuditService auditService =
            new AuditService();

    // MAKE PAYMENT
    public void makePayment(
            Payment payment
    ) {

        payment.setPaymentStatus(
                "SUCCESS"
        );

        paymentDAO.savePayment(
                payment
        );

        auditService.logAction(
                "Payment Completed : "
                        + payment.getBookingId()
        );

        System.out.println(
                "\nPayment Successful"
        );
    }

    // PROCESS PAYMENT
    public void processPayment(
            int paymentId
    ) {

        Payment payment =
                paymentDAO.getPaymentById(
                        paymentId
                );

        if (payment == null) {

            System.out.println(
                    "\nPayment Not Found"
            );

            return;
        }

        payment.setPaymentStatus(
                "SUCCESS"
        );

        paymentDAO.updatePayment(
                payment
        );

        auditService.logAction(
                "Payment Processed : "
                        + paymentId
        );

        System.out.println(
                "\nPayment Processed Successfully"
        );
    }

    // VIEW PAYMENTS
    public void viewPayments() {

        List<Payment> payments =
                paymentDAO.getAllPayments();

        if (payments == null
                || payments.isEmpty()) {

            System.out.println(
                    "\nNo Payments Found"
            );

            return;
        }

        System.out.println(
                "\n===== PAYMENT LIST ====="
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
                    "Amount : "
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
        }
    }

    // DELETE PAYMENT
    public void deletePayment(
            int paymentId
    ) {

        paymentDAO.deletePayment(
                paymentId
        );

        auditService.logAction(
                "Payment Deleted : "
                        + paymentId
        );

        System.out.println(
                "\nPayment Deleted Successfully"
        );
    }
}