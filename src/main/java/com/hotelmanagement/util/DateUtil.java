package com.hotelmanagement.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    // CURRENT DATE
    public static String getCurrentDate() {

        return LocalDate.now()
                .toString();
    }

    // CURRENT DATE TIME
    public static String getCurrentDateTime() {

        return LocalDateTime.now()
                .toString();
    }

    // FORMAT DATE
    public static String formatDate(
            LocalDate date
    ) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy"
                );

        return date.format(
                formatter
        );
    }
}