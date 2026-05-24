package com.hotelmanagement.util;

public class EmailUtil {

    // SEND EMAIL
    public static void sendEmail(
            String to,
            String subject,
            String message
    ) {

        System.out.println(
                "\n===== EMAIL ====="
        );

        System.out.println(
                "To : "
                        + to
        );

        System.out.println(
                "Subject : "
                        + subject
        );

        System.out.println(
                "Message : "
                        + message
        );

        System.out.println(
                "\nEmail Sent Successfully"
        );
    }
}