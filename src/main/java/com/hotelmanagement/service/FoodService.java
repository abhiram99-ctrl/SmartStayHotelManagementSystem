package com.hotelmanagement.service;

import com.hotelmanagement.DAO.FoodItemDAO;
import com.hotelmanagement.entity.FoodItem;

import java.util.List;

public class FoodService {

    private final FoodItemDAO foodItemDAO =
            new FoodItemDAO();

    // ADD FOOD ITEM
    public void addFoodItem(
            FoodItem foodItem
    ) {

        foodItemDAO.saveFoodItem(
                foodItem
        );

        System.out.println(
                "\nFood Item Added Successfully"
        );
    }

    // GET FOOD BY ID
    public FoodItem getFoodById(
            int foodId
    ) {

        return foodItemDAO.getFoodById(
                foodId
        );
    }

    // VIEW FOOD MENU
    public void viewFoodMenu() {

        List<FoodItem> foodItems =
                foodItemDAO.getAllFoodItems();

        if (foodItems == null
                || foodItems.isEmpty()) {

            System.out.println(
                    "\nFood Menu Empty"
            );

            return;
        }

        System.out.println(
                "\n===== FOOD MENU ====="
        );

        for (FoodItem item : foodItems) {

            System.out.println(
                    "\nFood ID : "
                            + item.getFoodItemId()
            );

            System.out.println(
                    "Item Name : "
                            + item.getItemName()
            );

            System.out.println(
                    "Price : ₹"
                            + item.getPrice()
            );
        }
    }

    // UPDATE FOOD ITEM
    public void updateFoodItem(
            FoodItem foodItem
    ) {

        foodItemDAO.updateFoodItem(
                foodItem
        );

        System.out.println(
                "\nFood Item Updated Successfully"
        );
    }

    // DELETE FOOD ITEM
    public void deleteFoodItem(
            int foodItemId
    ) {

        foodItemDAO.deleteFoodItem(
                foodItemId
        );

        System.out.println(
                "\nFood Item Deleted Successfully"
        );
    }
}