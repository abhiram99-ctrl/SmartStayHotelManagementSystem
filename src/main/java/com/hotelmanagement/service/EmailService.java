package com.hotelmanagement.service;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService {

    // SEND EMAIL
    public void sendEmail(
            String toEmail,
            String subject,
            String messageText
    ) {

        // HOTEL EMAIL
        final String fromEmail =
                "hotelmanagement952@gmail.com";

        // APP PASSWORD
        final String password =
                "ohyzhhusyrzwgnsc";

        // SMTP PROPERTIES
        Properties properties =
                new Properties();

        properties.put(
                "mail.smtp.auth",
                "true"
        );

        properties.put(
                "mail.smtp.starttls.enable",
                "true"
        );

        properties.put(
                "mail.smtp.host",
                "smtp.gmail.com"
        );

        properties.put(
                "mail.smtp.port",
                "587"
        );

        // CREATE SESSION
        Session session =
                Session.getInstance(

                        properties,

                        new Authenticator() {

                            @Override
                            protected PasswordAuthentication
                            getPasswordAuthentication() {

                                return new PasswordAuthentication(
                                        fromEmail,
                                        password
                                );
                            }
                        }
                );

        try {

            // CREATE MESSAGE
            Message message =
                    new MimeMessage(
                            session
                    );

            // FROM
            message.setFrom(
                    new InternetAddress(
                            fromEmail,
                            "SmartStay Hotel"
                    )
            );

            // TO
            message.setRecipients(
                    Message.RecipientType.TO,

                    InternetAddress.parse(
                            toEmail
                    )
            );

            // SUBJECT
            message.setSubject(
                    subject
            );

            // BODY
            message.setText(

                    "Dear Customer,\n\n"

                            + messageText

                            + "\n\n"

                            + "Thank You For Choosing SmartStay Hotel."

                            + "\n\nRegards,\n"

                            + "SmartStay Hotel Team"
            );

            // SEND EMAIL
            Transport.send(
                    message
            );

            System.out.println(
                    "\n===== REAL EMAIL SENT SUCCESSFULLY ====="
            );

        } catch (Exception e) {

            System.out.println(
                    "\nEMAIL SENDING FAILED"
            );

            e.printStackTrace();
        }
    }
}