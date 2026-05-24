package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "waiting_list")
public class WaitingList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int waitingId;

    private String customerName;

    private String phone;

    private String roomType;

    // GET WAITING ID
    public int getWaitingId() {
        return waitingId;
    }

    // SET WAITING ID
    public void setWaitingId(int waitingId) {
        this.waitingId = waitingId;
    }

    // GET CUSTOMER NAME
    public String getCustomerName() {
        return customerName;
    }

    // SET CUSTOMER NAME
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // GET PHONE
    public String getPhone() {
        return phone;
    }

    // SET PHONE
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // GET ROOM TYPE
    public String getRoomType() {
        return roomType;
    }

    // SET ROOM TYPE
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
}