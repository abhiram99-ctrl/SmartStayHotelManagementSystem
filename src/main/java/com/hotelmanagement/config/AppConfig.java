package com.hotelmanagement.config;

public class AppConfig {

    // Application Name
    public static final String APP_NAME =
            "Enterprise Hotel Management System";

    // Database Name
    public static final String DATABASE_NAME =
            "hotel_management";

    // Email Configuration
    public static final String EMAIL =
            "your_email@gmail.com";

    public static final String EMAIL_PASSWORD =
            "your_app_password";

    // Booking Timeout
    public static final int BOOKING_TIMEOUT_MINUTES = 10;

    // Loyalty Points
    public static final int LOYALTY_POINTS_PER_BOOKING = 100;

    // Tax Percentage
    public static final double TAX_PERCENTAGE = 18.0;

    // Private Constructor
    private AppConfig() {
    }
}