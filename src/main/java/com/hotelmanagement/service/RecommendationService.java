package com.hotelmanagement.service;

import com.hotelmanagement.entity.Room;

import java.util.List;

public class RecommendationService {

    // SUGGEST ROOMS
    public boolean suggestRooms(

            List<Room> rooms,
            double budget
    ) {

        System.out.println(
                "\n===== ROOM SUGGESTIONS ====="
        );

        boolean roomFound =
                false;

        for (Room room : rooms) {

            // CHECK BUDGET + AVAILABILITY
            if (room.getPrice() <= budget
                    && room.isAvailable()) {

                System.out.println(
                        "\nRoom Number : "
                                + room.getRoomNumber()
                );

                System.out.println(
                        "Room Type : "
                                + room.getRoomType()
                );

                System.out.println(
                        "Price : "
                                + room.getPrice()
                );

                roomFound = true;
            }
        }

        // NO ROOMS FOUND
        if (!roomFound) {

            System.out.println(
                    "\nNo Rooms Found Under Budget"
            );

            return false;
        }

        return true;
    }
}