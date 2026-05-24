package com.hotelmanagement.thread;

import com.hotelmanagement.service.EmailService;

public class EmailThread extends Thread {

    private final String to;
    private final String subject;
    private final String message;

    // CONSTRUCTOR
    public EmailThread(
            String to,
            String subject,
            String message
    ) {

        this.to =
                to;

        this.subject =
                subject;

        this.message =
                message;
    }

    @Override
    public void run() {

        EmailService emailService =
                new EmailService();

        emailService.sendEmail(
                to,
                subject,
                message
        );

        System.out.println(
                "\nEmail Thread Executed"
        );
    }
}