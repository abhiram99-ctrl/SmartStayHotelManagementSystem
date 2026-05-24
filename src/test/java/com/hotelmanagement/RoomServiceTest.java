package com.hotelmanagement;

import com.hotelmanagement.entity.Room;
import com.hotelmanagement.enums.RoomStatus;
import com.hotelmanagement.service.RoomService;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RoomServiceTest {

    private final RoomService roomService =
            new RoomService();

    @Test
    void roomAvailabilityTest() {

        Room room = new Room();

        room.setRoomNumber(101);

        room.setRoomStatus(
                RoomStatus.AVAILABLE
        );

        boolean result =
                roomService.checkAvailability(
                        room
                );

        assertTrue(result);

        System.out.println(
                "Room Service Test Passed"
        );
    }
}