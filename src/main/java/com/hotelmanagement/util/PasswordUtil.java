package com.hotelmanagement.util;

public class PasswordUtil {

    // ENCRYPT PASSWORD
    public static String encryptPassword(
            String password
    ) {

        return Integer.toHexString(
                password.hashCode()
        );
    }

    // VERIFY PASSWORD
    public static boolean verifyPassword(
            String rawPassword,
            String encryptedPassword
    ) {

        return encryptPassword(
                rawPassword
        ).equals(
                encryptedPassword
        );
    }
}