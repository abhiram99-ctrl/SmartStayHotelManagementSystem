package com.hotelmanagement.menu;

import com.hotelmanagement.controller.UserController;
import com.hotelmanagement.entity.User;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner =
            new Scanner(System.in);

    // DISPLAY MAIN MENU
    public void displayMenu() {

        while (true) {

            System.out.println(
                    "\n===== SMARTSTAY HOTEL MANAGEMENT SYSTEM ====="
            );

            System.out.println(
                    "1. Customer Register"
            );

            System.out.println(
                    "2. Customer Login"
            );

            System.out.println(
                    "3. Receptionist Login"
            );

            System.out.println(
                    "4. Admin Login"
            );

            System.out.println(
                    "5. Exit"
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

                // CUSTOMER REGISTER
                case 1 -> {

                    scanner.nextLine();

                    UserController userController =
                            new UserController();

                    System.out.print(
                            "\nEnter Name : "
                    );

                    String name =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Email : "
                    );

                    String email =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Password : "
                    );

                    String password =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Phone : "
                    );

                    String phone =
                            scanner.nextLine();

                    userController.registerCustomer(
                            name,
                            email,
                            password,
                            phone
                    );
                }

                // CUSTOMER LOGIN
                case 2 -> {

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Email : "
                    );

                    String email =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Password : "
                    );

                    String password =
                            scanner.nextLine();

                    UserController userController =
                            new UserController();

                    boolean loginSuccess =
                            userController.loginUser(
                                    email,
                                    password
                            );

                    // LOGIN SUCCESS
                    if (loginSuccess) {

                        // GET CUSTOMER DETAILS
                        User customer =
                                userController
                                        .getUserByEmail(
                                                email
                                        );

                        System.out.println(
                                "\nLogin Successful"
                        );

                        if (customer != null) {

                            System.out.println(
                                    "Welcome Back "
                                            + customer.getName()
                            );

                        } else {

                            System.out.println(
                                    "Welcome Back Customer"
                            );
                        }

                        // OPEN CUSTOMER MENU
                        CustomerMenu customerMenu =
                                new CustomerMenu();

                        customerMenu.displayMenu();

                    } else {

                        System.out.println(
                                "\nInvalid Email Or Password"
                        );
                    }
                }

                // RECEPTIONIST LOGIN
                case 3 -> {

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Receptionist Email : "
                    );

                    String receptionistEmail =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Password : "
                    );

                    String receptionistPassword =
                            scanner.nextLine();

                    // FIXED RECEPTIONIST LOGIN
                    if (receptionistEmail.equals(
                            "reception@smartstay.com")

                            && receptionistPassword.equals(
                            "reception123")) {

                        System.out.println(
                                "\nReceptionist Login Successful"
                        );

                        // OPEN RECEPTIONIST MENU
                        ReceptionistMenu receptionistMenu =
                                new ReceptionistMenu();

                        receptionistMenu.displayMenu();

                    } else {

                        System.out.println(
                                "\nInvalid Receptionist Credentials"
                        );
                    }
                }

                // ADMIN LOGIN
                case 4 -> {

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Admin Email : "
                    );

                    String adminEmail =
                            scanner.nextLine();

                    System.out.print(
                            "Enter Password : "
                    );

                    String adminPassword =
                            scanner.nextLine();

                    // FIXED ADMIN LOGIN
                    if (adminEmail.equals(
                            "admin@smartstay.com")

                            && adminPassword.equals(
                            "admin123")) {

                        System.out.println(
                                "\nAdmin Login Successful"
                        );

                        // OPEN ADMIN MENU
                        AdminMenu adminMenu =
                                new AdminMenu();

                        adminMenu.displayMenu();

                    } else {

                        System.out.println(
                                "\nInvalid Admin Credentials"
                        );
                    }
                }

                // EXIT
                case 5 -> {

                    System.out.println(
                            "\nThank You For Using SmartStay Hotel Management System"
                    );

                    System.exit(0);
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