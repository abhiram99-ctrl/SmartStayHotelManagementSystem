package com.hotelmanagement.service;

import com.hotelmanagement.DAO.RoomDAO;
import com.hotelmanagement.entity.Room;

import java.util.List;

public class RoomService {

    private final RoomDAO roomDAO =
            new RoomDAO();

    // ADD ROOM
    public void addRoom(
            Room room
    ) {

        roomDAO.saveRoom(
                room
        );

        System.out.println(
                "\nRoom Added Successfully"
        );
    }

    // GET ALL ROOMS
    public List<Room> getAllRooms() {

        return roomDAO.getAllRooms();
    }

    // VIEW ROOMS
    public void viewRooms() {

        List<Room> rooms =
                roomDAO.getAllRooms();

        if (rooms == null
                || rooms.isEmpty()) {

            System.out.println(
                    "\nNo Rooms Available"
            );

            return;
        }

        System.out.println(
                "\n===== ROOM LIST ====="
        );

        for (Room room : rooms) {

            System.out.println(
                    "\nRoom ID : "
                            + room.getRoomId()
            );

            System.out.println(
                    "Room Number : "
                            + room.getRoomNumber()
            );

            System.out.println(
                    "Room Type : "
                            + room.getRoomType()
            );

            System.out.println(
                    "Price : ₹"
                            + room.getPrice()
            );

            System.out.println(
                    "Available : "
                            + room.isAvailable()
            );
        }
    }

    // UPDATE ROOM
    public void updateRoom(
            Room room
    ) {

        roomDAO.updateRoom(
                room
        );

        System.out.println(
                "\nRoom Updated Successfully"
        );
    }

    // DELETE ROOM
    public void deleteRoom(
            int roomId
    ) {

        roomDAO.deleteRoom(
                roomId
        );

        System.out.println(
                "\nRoom Deleted Successfully"
        );
    }

    // FIND ROOM BY ROOM NUMBER
    public Room findRoomByNumber(
            String roomNumber
    ) {

        List<Room> rooms =
                roomDAO.getAllRooms();

        for (Room room : rooms) {

            if (room.getRoomNumber()
                    .equals(roomNumber)) {

                return room;
            }
        }

        return null;
    }

    // CHECK ROOM AVAILABILITY
    public boolean isRoomAvailable(
            String roomNumber
    ) {

        Room room =
                findRoomByNumber(
                        roomNumber
                );

        return room != null
                && room.isAvailable();
    }

    // VIEW AVAILABLE ROOMS
    public void viewAvailableRooms() {

        List<Room> rooms =
                roomDAO.getAvailableRooms();

        if (rooms == null
                || rooms.isEmpty()) {

            System.out.println(
                    "\nNo Available Rooms"
            );

            return;
        }

        System.out.println(
                "\n===== AVAILABLE ROOMS ====="
        );

        for (Room room : rooms) {

            System.out.println(
                    "\nRoom Number : "
                            + room.getRoomNumber()
            );

            System.out.println(
                    "Room Type : "
                            + room.getRoomType()
            );

            System.out.println(
                    "Price : ₹"
                            + room.getPrice()
            );
        }
    }

    // UPDATE ROOM AVAILABILITY
    public void updateRoomAvailability(
            String roomNumber,
            boolean available
    ) {

        roomDAO.updateRoomAvailability(
                roomNumber,
                available
        );
    }
}