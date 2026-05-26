package com.hotelmanagement.menu;

import com.hotelmanagement.controller.UserController;
import com.hotelmanagement.entity.User;

import java.util.Scanner;

public class MainMenu {

    private final Scanner scanner =
            new Scanner(System.in);

    private final UserController userController =
            new UserController();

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

            scanner.nextLine();

            switch (choice) {

                // CUSTOMER REGISTER
                case 1 -> {

                    System.out.print(
                            "\nEnter Name : "
                    );

                    String name =
                            scanner.nextLine();

                    // NAME VALIDATION
                    if (!name.matches("[a-zA-Z ]+")) {

                        System.out.println(
                                "\nInvalid Name"
                        );

                        break;
                    }

                    System.out.print(
                            "Enter Email : "
                    );

                    String email =
                            scanner.nextLine();

                    // EMAIL VALIDATION
                    if (!email.matches(
                            "^[A-Za-z0-9+_.-]+@(.+)$"
                    )) {

                        System.out.println(
                                "\nInvalid Email Format"
                        );

                        break;
                    }

                    System.out.print(
                            "Enter Password : "
                    );

                    String password =
                            scanner.nextLine();

                    // PASSWORD VALIDATION
                    if (password.length() < 4) {

                        System.out.println(
                                "\nPassword Too Short"
                        );

                        break;
                    }

                    System.out.print(
                            "Enter Phone : "
                    );

                    String phone =
                            scanner.nextLine();

                    // PHONE VALIDATION
                    if (!phone.matches("\\d{10}")) {

                        System.out.println(
                                "\nInvalid Phone Number"
                        );

                        break;
                    }

                    User user =
                            new User();

                    user.setName(
                            name
                    );

                    user.setEmail(
                            email
                    );

                    user.setPassword(
                            password
                    );

                    user.setPhone(
                            phone
                    );

                    userController.registerUser(
                            user
                    );

                    System.out.println(
                            "\nUser Registered Successfully"
                    );
                }

                // CUSTOMER LOGIN
                case 2 -> {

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

                    boolean loginSuccess =
                            userController.loginUser(

                                    email,
                                    password
                            );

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

                    if (email.equals(
                            "reception@smartstay.com"
                    ) && password.equals(
                            "reception123"
                    )) {

                        System.out.println(
                                "\nReceptionist Login Successful"
                        );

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

                    if (email.equals(
                            "admin@smartstay.com"
                    ) && password.equals(
                            "admin123"
                    )) {

                        System.out.println(
                                "\nAdmin Login Successful"
                        );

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