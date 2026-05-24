package com.hotelmanagement.main;

import com.hotelmanagement.menu.MainMenu;

public class HotelManagementApp {

    public static void main(String[] args) {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "     SMARTSTAY HOTEL MANAGEMENT"
        );

        System.out.println(
                "======================================"
        );

        System.out.println(
                "\nSystem Starting..."
        );

        // LOAD MAIN MENU
        MainMenu mainMenu =
                new MainMenu();

        // START APPLICATION
        mainMenu.displayMenu();

        System.out.println(
                "\nApplication Closed"
        );
    }
}