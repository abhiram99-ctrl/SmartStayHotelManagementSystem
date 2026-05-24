package com.hotelmanagement.menu;

import com.hotelmanagement.controller.BookingController;
import com.hotelmanagement.controller.FoodController;
import com.hotelmanagement.controller.PaymentController;

import com.hotelmanagement.entity.Booking;
import com.hotelmanagement.entity.Feedback;
import com.hotelmanagement.entity.FoodItem;
import com.hotelmanagement.entity.Payment;
import com.hotelmanagement.entity.ServiceRequest;

import com.hotelmanagement.service.BillService;
import com.hotelmanagement.service.FeedbackService;
import com.hotelmanagement.service.FoodService;
import com.hotelmanagement.service.RecommendationService;
import com.hotelmanagement.service.RoomService;
import com.hotelmanagement.service.ServiceRequestService;

import java.time.LocalDate;
import java.util.Scanner;

public class CustomerMenu {

    private final Scanner scanner =
            new Scanner(System.in);

    private final BookingController bookingController =
            new BookingController();

    private final FoodController foodController =
            new FoodController();

    private final PaymentController paymentController =
            new PaymentController();

    // DISPLAY CUSTOMER MENU
    public void displayMenu() {

        while (true) {

            System.out.println(
                    "\n===== CUSTOMER MENU ====="
            );

            System.out.println(
                    "1. Suggest & Book Room"
            );

            System.out.println(
                    "2. Order Food"
            );

            System.out.println(
                    "3. Make Payment"
            );

            System.out.println(
                    "4. View Bookings"
            );

            System.out.println(
                    "5. Request Room Service"
            );

            System.out.println(
                    "6. Give Feedback"
            );

            System.out.println(
                    "7. Cancel Booking"
            );

            System.out.println(
                    "8. Logout"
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

                // ROOM BOOKING
                case 1 -> {

                    System.out.print(
                            "\nEnter Budget : "
                    );

                    double budget =
                            scanner.nextDouble();

                    scanner.nextLine();

                    RoomService roomService =
                            new RoomService();

                    RecommendationService recommendationService =
                            new RecommendationService();

                    // CHECK AVAILABLE ROOMS
                    boolean roomsAvailable =
                            recommendationService.suggestRooms(
                                    roomService.getAllRooms(),
                                    budget
                            );

                    // STOP IF NO ROOMS FOUND
                    if (!roomsAvailable) {

                        break;
                    }

                    // CREATE BOOKING OBJECT
                    Booking booking =
                            new Booking();

                    // CUSTOMER NAME
                    System.out.print(
                            "\nEnter Customer Name : "
                    );

                    booking.setCustomerName(
                            scanner.nextLine()
                    );

                    // CUSTOMER EMAIL
                    System.out.print(
                            "Enter Email : "
                    );

                    booking.setCustomerEmail(
                            scanner.nextLine()
                    );

                    // PHONE NUMBER
                    System.out.print(
                            "Enter Phone Number : "
                    );

                    booking.setPhoneNumber(
                            scanner.nextLine()
                    );

                    // ROOM NUMBER
                    System.out.print(
                            "Enter Room Number To Book : "
                    );

                    booking.setRoomNumber(
                            scanner.nextLine()
                    );

                    // BOOKING DATE
                    booking.setBookingDate(
                            LocalDate.now()
                                    .toString()
                    );

                    // STATUS
                    booking.setStatus(
                            "BOOKED"
                    );

                    // SAVE BOOKING
                    bookingController.bookRoom(
                            booking
                    );
                }

                // FOOD ORDER
                case 2 -> {

                    foodController.viewFoodMenu();

                    System.out.print(
                            "\nEnter Food ID : "
                    );

                    int foodId =
                            scanner.nextInt();

                    scanner.nextLine();

                    FoodService foodService =
                            new FoodService();

                    FoodItem foodItem =
                            foodService.getFoodById(
                                    foodId
                            );

                    // INVALID FOOD
                    if (foodItem == null) {

                        System.out.println(
                                "\nInvalid Food ID"
                        );

                        break;
                    }

                    System.out.println(
                            "\nSelected Food : "
                                    + foodItem.getItemName()
                    );

                    System.out.println(
                            "Price : ₹"
                                    + foodItem.getPrice()
                    );

                    System.out.print(
                            "\nEnter Quantity : "
                    );

                    int quantity =
                            scanner.nextInt();

                    double foodTotal =
                            quantity * foodItem.getPrice();

                    BillService billService =
                            new BillService();

                    double finalBill =
                            billService.generateBill(
                                    0,
                                    foodTotal
                            );

                    scanner.nextLine();

                    System.out.print(
                            "\nEnter Payment Method : "
                    );

                    String paymentMethod =
                            scanner.nextLine();

                    Payment payment =
                            new Payment();

                    payment.setAmount(
                            finalBill
                    );

                    payment.setPaymentMethod(
                            paymentMethod
                    );

                    payment.setPaymentStatus(
                            "SUCCESS"
                    );

                    paymentController.makePayment(
                            payment
                    );

                    System.out.println(
                            "\nFood Ordered Successfully"
                    );

                    System.out.println(
                            "Total Bill : ₹"
                                    + finalBill
                    );
                }

                // PAYMENT
                case 3 -> {

                    Payment payment =
                            new Payment();

                    System.out.print(
                            "\nEnter Booking ID : "
                    );

                    payment.setBookingId(
                            scanner.nextInt()
                    );

                    System.out.print(
                            "Enter Amount : "
                    );

                    payment.setAmount(
                            scanner.nextDouble()
                    );

                    scanner.nextLine();

                    System.out.print(
                            "Enter Payment Method : "
                    );

                    payment.setPaymentMethod(
                            scanner.nextLine()
                    );

                    payment.setPaymentStatus(
                            "SUCCESS"
                    );

                    paymentController.makePayment(
                            payment
                    );
                }

                // VIEW BOOKINGS
                case 4 -> {

                    bookingController.viewBookings();
                }

                // ROOM SERVICE
                case 5 -> {

                    scanner.nextLine();

                    ServiceRequest request =
                            new ServiceRequest();

                    System.out.print(
                            "\nEnter Customer Name : "
                    );

                    request.setCustomerName(
                            scanner.nextLine()
                    );

                    System.out.println(
                            "\nService Types:"
                    );

                    System.out.println(
                            "1. Extra Pillow"
                    );

                    System.out.println(
                            "2. Food Delivery"
                    );

                    System.out.println(
                            "3. Room Cleaning"
                    );

                    System.out.println(
                            "4. AC Repair"
                    );

                    System.out.print(
                            "\nEnter Request Type : "
                    );

                    request.setRequestType(
                            scanner.nextLine()
                    );

                    ServiceRequestService requestService =
                            new ServiceRequestService();

                    requestService.createRequest(
                            request
                    );

                    System.out.println(
                            "\nRoom Service Request Submitted"
                    );
                }

                // FEEDBACK
                case 6 -> {

                    scanner.nextLine();

                    Feedback feedback =
                            new Feedback();

                    System.out.print(
                            "\nEnter Customer Name : "
                    );

                    feedback.setCustomerName(
                            scanner.nextLine()
                    );

                    System.out.print(
                            "Enter Feedback : "
                    );

                    feedback.setComments(
                            scanner.nextLine()
                    );

                    System.out.print(
                            "Enter Rating (1-5) : "
                    );

                    feedback.setRating(
                            scanner.nextInt()
                    );

                    FeedbackService feedbackService =
                            new FeedbackService();

                    feedbackService.submitFeedback(
                            feedback
                    );

                    System.out.println(
                            "\nThank You For Your Feedback"
                    );
                }

                // CANCEL BOOKING
                case 7 -> {

                    System.out.print(
                            "\nEnter Booking ID To Cancel : "
                    );

                    int bookingId =
                            scanner.nextInt();

                    bookingController.cancelBooking(
                            bookingId
                    );
                }

                // LOGOUT
                case 8 -> {

                    System.out.println(
                            "\nLogout Successful"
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