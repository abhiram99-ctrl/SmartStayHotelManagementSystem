package com.hotelmanagement.menu;

import com.hotelmanagement.controller.BookingController;
import com.hotelmanagement.controller.RoomController;

import com.hotelmanagement.service.ServiceRequestService;

import java.util.Scanner;

public class ReceptionistMenu {

    private final Scanner scanner =
            new Scanner(System.in);

    private final BookingController bookingController =
            new BookingController();

    private final RoomController roomController =
            new RoomController();

    private final ServiceRequestService
            requestService =
            new ServiceRequestService();

    // DISPLAY RECEPTIONIST MENU
    public void displayMenu() {

        while (true) {

            System.out.println(
                    "\n===== RECEPTIONIST MENU ====="
            );

            System.out.println(
                    "1. View Rooms"
            );

            System.out.println(
                    "2. View Bookings"
            );

            System.out.println(
                    "3. Cancel Booking"
            );

            System.out.println(
                    "4. View Service Requests"
            );

            System.out.println(
                    "5. Logout"
            );

            System.out.print(
                    "\nEnter Choice : "
            );

            // SAFE INPUT
            if (!scanner.hasNextInt()) {

                System.out.println(
                        "\nInvalid Input! Enter Numbers Only."
                );

                scanner.nextLine();

                continue;
            }

            int choice =
                    scanner.nextInt();

            switch (choice) {

                // VIEW ROOMS
                case 1 -> {

                    roomController.viewRooms();
                }

                // VIEW BOOKINGS
                case 2 -> {

                    bookingController.viewBookings();
                }

                // CANCEL BOOKING
                case 3 -> {

                    System.out.print(
                            "\nEnter Booking ID To Cancel : "
                    );

                    int bookingId =
                            scanner.nextInt();

                    bookingController.cancelBooking(
                            bookingId
                    );
                }

                // VIEW SERVICE REQUESTS
                case 4 -> {

                    requestService.viewRequests();
                }

                // LOGOUT
                case 5 -> {

                    System.out.println(
                            "\nReceptionist Logout Successful"
                    );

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