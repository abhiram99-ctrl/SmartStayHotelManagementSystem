package com.hotelmanagement.util;

public class BillCalculator {

    // CALCULATE ROOM BILL
    public static double calculateRoomBill(
            double pricePerDay,
            int days
    ) {

        return pricePerDay * days;
    }

    // CALCULATE FOOD BILL
    public static double calculateFoodBill(
            double price,
            int quantity
    ) {

        return price * quantity;
    }

    // CALCULATE TAX
    public static double calculateTax(
            double amount
    ) {

        return amount * 0.18;
    }

    // FINAL BILL
    public static double calculateFinalBill(
            double amount
    ) {

        return amount + calculateTax(
                amount
        );
    }
}