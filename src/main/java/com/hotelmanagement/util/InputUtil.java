package com.hotelmanagement.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner =
            new Scanner(System.in);

    // STRING INPUT
    public static String getString(
            String message
    ) {

        System.out.print(
                message
        );

        return scanner.nextLine();
    }

    // INTEGER INPUT
    public static int getInt(
            String message
    ) {

        System.out.print(
                message
        );

        return scanner.nextInt();
    }

    // DOUBLE INPUT
    public static double getDouble(
            String message
    ) {

        System.out.print(
                message
        );

        return scanner.nextDouble();
    }
}