package com.hotelmanagement.service;

public class BillService {

    public double generateBill(
            double roomPrice,
            double foodPrice
    ) {

        double gst =
                (roomPrice + foodPrice) * 0.18;

        double total =
                roomPrice + foodPrice + gst;

        System.out.println(
                "\n===== FINAL BILL ====="
        );

        System.out.println(
                "Room Charge : ₹"
                        + roomPrice
        );

        System.out.println(
                "Food Charge : ₹"
                        + foodPrice
        );

        System.out.println(
                "GST : ₹"
                        + gst
        );

        System.out.println(
                "Total Amount : ₹"
                        + total
        );

        return total;
    }
}