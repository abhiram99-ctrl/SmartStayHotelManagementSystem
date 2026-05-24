package com.hotelmanagement.DTO;

public class FoodOrderDTO {

    private int foodOrderId;

    private String foodName;

    private int quantity;

    private double price;

    // GETTERS

    public int getFoodOrderId() {
        return foodOrderId;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // SETTERS

    public void setFoodOrderId(int foodOrderId) {
        this.foodOrderId = foodOrderId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}