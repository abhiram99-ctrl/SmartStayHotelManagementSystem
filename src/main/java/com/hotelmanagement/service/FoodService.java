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

    // ORDER FOOD
    public void orderFood(

            int foodId,

            int quantity,

            String customerEmail
    ) {

        // GET FOOD ITEM
        FoodItem item =
                foodItemDAO.getFoodById(
                        foodId
                );

        // FOOD NOT FOUND
        if (item == null) {

            System.out.println(
                    "\nFood Item Not Found"
            );

            return;
        }

        // INVALID QUANTITY
        if (quantity <= 0) {

            System.out.println(
                    "\nInvalid Quantity"
            );

            return;
        }

        // CALCULATE TOTAL BILL
        double totalAmount =
                item.getPrice() * quantity;

        System.out.println(
                "\n===== FOOD BILL ====="
        );

        System.out.println(
                "Item Name : "
                        + item.getItemName()
        );

        System.out.println(
                "Quantity : "
                        + quantity
        );

        System.out.println(
                "Total Bill : ₹"
                        + totalAmount
        );

        // SEND FOOD BILL EMAIL
        EmailService emailService =
                new EmailService();

        emailService.sendEmail(

                customerEmail,

                "SmartStay Food Bill",

                "Dear Customer,\n\n"

                        + "Food Item : "
                        + item.getItemName()

                        + "\nQuantity : "
                        + quantity

                        + "\nTotal Bill : ₹"
                        + totalAmount

                        + "\n\nThank You For Ordering Food."
        );

        System.out.println(
                "\nFood Bill Sent To Email Successfully"
        );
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