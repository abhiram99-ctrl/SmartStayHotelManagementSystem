package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")

public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int bookingId;

    private String customerName;

    private String customerEmail;

    private String phoneNumber;

    private String roomNumber;

    private String bookingDate;

    private String status;

    // GET BOOKING ID
    public int getBookingId() {

        return bookingId;
    }

    // SET BOOKING ID
    public void setBookingId(
            int bookingId
    ) {

        this.bookingId = bookingId;
    }

    // GET CUSTOMER NAME
    public String getCustomerName() {

        return customerName;
    }

    // SET CUSTOMER NAME
    public void setCustomerName(
            String customerName
    ) {

        this.customerName = customerName;
    }

    // GET CUSTOMER EMAIL
    public String getCustomerEmail() {

        return customerEmail;
    }

    // SET CUSTOMER EMAIL
    public void setCustomerEmail(
            String customerEmail
    ) {

        this.customerEmail = customerEmail;
    }

    // GET PHONE NUMBER
    public String getPhoneNumber() {

        return phoneNumber;
    }

    // SET PHONE NUMBER
    public void setPhoneNumber(
            String phoneNumber
    ) {

        this.phoneNumber = phoneNumber;
    }

    // GET ROOM NUMBER
    public String getRoomNumber() {

        return roomNumber;
    }

    // SET ROOM NUMBER
    public void setRoomNumber(
            String roomNumber
    ) {

        this.roomNumber = roomNumber;
    }

    // GET BOOKING DATE
    public String getBookingDate() {

        return bookingDate;
    }

    // SET BOOKING DATE
    public void setBookingDate(
            String bookingDate
    ) {

        this.bookingDate = bookingDate;
    }

    // GET STATUS
    public String getStatus() {

        return status;
    }

    // SET STATUS
    public void setStatus(
            String status
    ) {

        this.status = status;
    }
}