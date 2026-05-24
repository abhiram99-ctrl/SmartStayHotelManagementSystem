package com.hotelmanagement.util;

import java.time.LocalDateTime;

public class LoggerUtil {

    // LOG MESSAGE
    public static void log(
            String message
    ) {

        System.out.println(
                "\n["
                        + LocalDateTime.now()
                        + "] "
                        + message
        );
    }
}