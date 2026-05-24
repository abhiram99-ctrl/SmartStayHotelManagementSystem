package com.hotelmanagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "food_orders")
public class FoodOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int foodOrderId;

    private String foodName;

    private int quantity;

    private double price;

    // GET FOOD ORDER ID
    public int getFoodOrderId() {
        return foodOrderId;
    }

    // SET FOOD ORDER ID
    public void setFoodOrderId(int foodOrderId) {
        this.foodOrderId = foodOrderId;
    }

    // GET FOOD NAME
    public String getFoodName() {
        return foodName;
    }

    // SET FOOD NAME
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    // GET QUANTITY
    public int getQuantity() {
        return quantity;
    }

    // SET QUANTITY
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // GET PRICE
    public double getPrice() {
        return price;
    }

    // SET PRICE
    public void setPrice(double price) {
        this.price = price;
    }
}