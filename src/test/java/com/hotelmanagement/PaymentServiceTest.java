package com.hotelmanagement;

import com.hotelmanagement.service.PaymentService;

import org.junit.jupiter.api.Test;

public class PaymentServiceTest {

    private final PaymentService paymentService =
            new PaymentService();

    @Test
    void paymentSuccessTest() {

        paymentService.processPayment(
                5000
        );

        System.out.println(
                "Payment Test Passed"
        );
    }
}