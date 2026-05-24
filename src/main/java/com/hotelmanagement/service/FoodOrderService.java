package com.hotelmanagement.service;

import com.hotelmanagement.DAO.FoodOrderDAO;
import com.hotelmanagement.entity.FoodOrder;

import java.util.List;

public class FoodOrderService {

    private final FoodOrderDAO foodOrderDAO =
            new FoodOrderDAO();

    private final AuditService auditService =
            new AuditService();

    // PLACE FOOD ORDER
    public void placeOrder(
            FoodOrder foodOrder
    ) {

        foodOrderDAO.saveFoodOrder(
                foodOrder
        );

        auditService.logAction(
                "Food Ordered : "
                        + foodOrder.getFoodName()
        );

        System.out.println(
                "\nFood Order Placed Successfully"
        );
    }

    // VIEW FOOD ORDERS
    public void viewOrders() {

        List<FoodOrder> orders =
                foodOrderDAO.getAllFoodOrders();

        if (orders == null
                || orders.isEmpty()) {

            System.out.println(
                    "\nNo Food Orders Found"
            );

            return;
        }

        System.out.println(
                "\n===== FOOD ORDERS ====="
        );

        for (FoodOrder order : orders) {

            System.out.println(
                    "\nOrder ID : "
                            + order.getFoodOrderId()
            );

            System.out.println(
                    "Food Name : "
                            + order.getFoodName()
            );

            System.out.println(
                    "Quantity : "
                            + order.getQuantity()
            );

            System.out.println(
                    "Price : "
                            + order.getPrice()
            );
        }
    }

    // DELETE FOOD ORDER
    public void deleteOrder(
            int orderId
    ) {

        foodOrderDAO.deleteFoodOrder(
                orderId
        );

        auditService.logAction(
                "Food Order Deleted : "
                        + orderId
        );

        System.out.println(
                "\nFood Order Deleted Successfully"
        );
    }
}