package com.hotelmanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "loyalty")
public class Loyalty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int loyaltyId;

    private String customerName;

    private int points;

    // GETTER
    public int getLoyaltyId() {
        return loyaltyId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getPoints() {
        return points;
    }

    // SETTER
    public void setLoyaltyId(int loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}