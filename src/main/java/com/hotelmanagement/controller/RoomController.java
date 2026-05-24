package com.hotelmanagement.controller;

import com.hotelmanagement.entity.Room;
import com.hotelmanagement.service.RoomService;

public class RoomController {

    private final RoomService roomService =
            new RoomService();

    // ADD ROOM
    public void addRoom(
            Room room
    ) {

        roomService.addRoom(
                room
        );
    }

    // VIEW ROOMS
    public void viewRooms() {

        roomService.viewRooms();
    }

    // UPDATE ROOM
    public void updateRoom(
            Room room
    ) {

        roomService.updateRoom(
                room
        );
    }

    // DELETE ROOM
    public void deleteRoom(
            int roomId
    ) {

        roomService.deleteRoom(
                roomId
        );
    }
}