package com.hotelmanagement.util;

public class ValidationUtil {

    // VALIDATE EMAIL
    public static boolean isValidEmail(
            String email
    ) {

        return email != null
                && email.contains("@");
    }

    // VALIDATE PASSWORD
    public static boolean isValidPassword(
            String password
    ) {

        return password != null
                && password.length() >= 4;
    }

    // VALIDATE PHONE
    public static boolean isValidPhone(
            String phone
    ) {

        return phone != null
                && phone.length() == 10;
    }
}