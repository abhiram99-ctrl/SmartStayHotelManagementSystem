package com.hotelmanagement.controller;

import com.hotelmanagement.entity.Payment;
import com.hotelmanagement.service.PaymentService;

public class PaymentController {

    private final PaymentService paymentService =
            new PaymentService();

    // MAKE PAYMENT
    public void makePayment(
            Payment payment
    ) {

        paymentService.makePayment(
                payment
        );
    }

    // VIEW PAYMENTS
    public void viewPayments() {

        paymentService.viewPayments();
    }

    // DELETE PAYMENT
    public void deletePayment(
            int paymentId
    ) {

        paymentService.deletePayment(
                paymentId
        );
    }
}