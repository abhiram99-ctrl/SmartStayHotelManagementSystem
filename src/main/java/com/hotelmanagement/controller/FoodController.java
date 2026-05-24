package com.hotelmanagement.controller;

import com.hotelmanagement.entity.FoodItem;
import com.hotelmanagement.entity.FoodOrder;
import com.hotelmanagement.service.FoodOrderService;
import com.hotelmanagement.service.FoodService;

public class FoodController {

    private final FoodService foodService =
            new FoodService();

    private final FoodOrderService foodOrderService =
            new FoodOrderService();

    // ADD FOOD ITEM
    public void addFoodItem(
            FoodItem foodItem
    ) {

        foodService.addFoodItem(
                foodItem
        );
    }

    // VIEW FOOD MENU
    public void viewFoodMenu() {

        foodService.viewFoodMenu();
    }

    // PLACE FOOD ORDER
    public void placeOrder(
            FoodOrder foodOrder
    ) {

        foodOrderService.placeOrder(
                foodOrder
        );
    }

    // VIEW FOOD ORDERS
    public void viewOrders() {

        foodOrderService.viewOrders();
    }
}