package com.hotelmanagement.menu;

import com.hotelmanagement.controller.AuditController;
import com.hotelmanagement.controller.RoomController;
import com.hotelmanagement.controller.UserController;

import com.hotelmanagement.service.FeedbackService;
import com.hotelmanagement.service.RevenueService;
import com.hotelmanagement.service.ServiceRequestService;

import java.util.Scanner;

public class AdminMenu {

    private final Scanner scanner =
            new Scanner(System.in);

    private final RoomController roomController =
            new RoomController();

    private final UserController userController =
            new UserController();

    private final AuditController auditController =
            new AuditController();

    // DISPLAY ADMIN MENU
    public void displayMenu() {

        while (true) {

            System.out.println(
                    "\n===== ADMIN MENU ====="
            );

            System.out.println(
                    "1. View All Users"
            );

            System.out.println(
                    "2. View Rooms"
            );

            System.out.println(
                    "3. View Audit Logs"
            );

            System.out.println(
                    "4. Delete User"
            );

            System.out.println(
                    "5. View Revenue Report"
            );

            System.out.println(
                    "6. View Feedbacks"
            );

            System.out.println(
                    "7. View Service Requests"
            );

            System.out.println(
                    "8. Back"
            );

            System.out.print(
                    "\nEnter Choice : "
            );

            int choice =
                    scanner.nextInt();

            switch (choice) {

                // VIEW USERS
                case 1 -> {

                    userController.viewAllUsers();
                }

                // VIEW ROOMS
                case 2 -> {

                    roomController.viewRooms();
                }

                // VIEW AUDIT LOGS
                case 3 -> {

                    auditController.viewLogs();
                }

                // DELETE USER
                case 4 -> {

                    System.out.print(
                            "\nEnter User ID : "
                    );

                    int userId =
                            scanner.nextInt();

                    userController.deleteUser(
                            userId
                    );
                }

                // VIEW REVENUE REPORT
                case 5 -> {

                    RevenueService revenueService =
                            new RevenueService();

                    revenueService.generateRevenueReport();
                }

                // VIEW FEEDBACKS
                case 6 -> {

                    FeedbackService feedbackService =
                            new FeedbackService();

                    feedbackService.viewFeedbacks();
                }

                // VIEW SERVICE REQUESTS
                case 7 -> {

                    ServiceRequestService requestService =
                            new ServiceRequestService();

                    requestService.viewRequests();
                }

                // BACK
                case 8 -> {

                    return;
                }

                // INVALID
                default -> {

                    System.out.println(
                            "\nInvalid Choice"
                    );
                }
            }
        }
    }
}