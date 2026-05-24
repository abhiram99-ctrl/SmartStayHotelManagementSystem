package com.hotelmanagement.service;

public class SMSService {

    // SEND SMS
    public void sendSMS(
            String phoneNumber,
            String message
    ) {

        System.out.println(
                "\n===== SMS SENT ====="
        );

        System.out.println(
                "Phone Number : "
                        + phoneNumber
        );

        System.out.println(
                "Message : "
                        + message
        );
    }
}