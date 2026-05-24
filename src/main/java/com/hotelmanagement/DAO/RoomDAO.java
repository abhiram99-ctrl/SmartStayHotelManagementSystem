package com.hotelmanagement.DAO;

import com.hotelmanagement.config.HibernateUtil;
import com.hotelmanagement.entity.Room;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    // SAVE ROOM
    public void saveRoom(
            Room room
    ) {

        Transaction transaction = null;

        // VALIDATION
        if (room == null) {

            System.out.println(
                    "\nInvalid Room Data"
            );

            return;
        }

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            // CHECK DUPLICATE ROOM NUMBER
            Room existingRoom =
                    session.createQuery(
                                    "FROM Room WHERE roomNumber = :roomNumber",
                                    Room.class
                            )
                            .setParameter(
                                    "roomNumber",
                                    room.getRoomNumber()
                            )
                            .uniqueResult();

            if (existingRoom != null) {

                System.out.println(
                        "\nRoom Number Already Exists"
                );

                return;
            }

            transaction =
                    session.beginTransaction();

            session.persist(
                    room
            );

            transaction.commit();

            System.out.println(
                    "\n================================="
            );

            System.out.println(
                    "ROOM ADDED SUCCESSFULLY"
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
                    "Price : "
                            + room.getPrice()
            );

            System.out.println(
                    "================================="
            );

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Adding Room"
            );

            e.printStackTrace();
        }
    }

    // GET ROOM BY ID
    public Room getRoomById(
            int roomId
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.get(
                    Room.class,
                    roomId
            );

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Room"
            );

            e.printStackTrace();

            return null;
        }
    }

    // GET ROOM BY ROOM NUMBER
    public Room getRoomByNumber(
            String roomNumber
    ) {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                            "FROM Room WHERE roomNumber = :roomNumber",
                            Room.class
                    )
                    .setParameter(
                            "roomNumber",
                            roomNumber
                    )
                    .uniqueResult();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Room"
            );

            e.printStackTrace();

            return null;
        }
    }

    // VIEW ALL ROOMS
    public List<Room> getAllRooms() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM Room",
                    Room.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Rooms"
            );

            e.printStackTrace();

            return new ArrayList<>();
        }
    }

    // VIEW AVAILABLE ROOMS
    public List<Room> getAvailableRooms() {

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            return session.createQuery(
                    "FROM Room WHERE available = true",
                    Room.class
            ).list();

        } catch (Exception e) {

            System.out.println(
                    "\nError Fetching Available Rooms"
            );

            e.printStackTrace();

            return new ArrayList<>();
        }
    }

    // UPDATE ROOM AVAILABILITY
    public void updateRoomAvailability(
            String roomNumber,
            boolean availability
    ) {

        Transaction transaction = null;

        Session session = null;

        try {

            session =
                    HibernateUtil
                            .getSessionFactory()
                            .openSession();

            transaction =
                    session.beginTransaction();

            Room room =
                    session.createQuery(

                                    "FROM Room WHERE roomNumber = :roomNumber",
                                    Room.class
                            )
                            .setParameter(
                                    "roomNumber",
                                    roomNumber
                            )
                            .uniqueResult();

            // ROOM FOUND
            if (room != null) {

                room.setAvailable(
                        availability
                );

                session.merge(
                        room
                );

                System.out.println(
                        "\n================================="
                );

                System.out.println(
                        "ROOM AVAILABILITY UPDATED"
                );

                System.out.println(
                        "Room Number : "
                                + room.getRoomNumber()
                );

                System.out.println(
                        "Availability : "
                                + (availability
                                ? "AVAILABLE"
                                : "NOT AVAILABLE")
                );

                System.out.println(
                        "================================="
                );

            } else {

                System.out.println(
                        "\nRoom Not Found"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Room Availability"
            );

            e.printStackTrace();

        } finally {

            // CLOSE SESSION SAFELY
            if (session != null) {

                session.close();
            }
        }
    }

    // UPDATE ROOM
    public void updateRoom(
            Room room
    ) {

        Transaction transaction = null;

        // VALIDATION
        if (room == null) {

            System.out.println(
                    "\nInvalid Room Data"
            );

            return;
        }

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            session.merge(
                    room
            );

            transaction.commit();

            System.out.println(
                    "\n================================="
            );

            System.out.println(
                    "ROOM UPDATED SUCCESSFULLY"
            );

            System.out.println(
                    "Room Number : "
                            + room.getRoomNumber()
            );

            System.out.println(
                    "================================="
            );

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Updating Room"
            );

            e.printStackTrace();
        }
    }

    // DELETE ROOM
    public void deleteRoom(
            int roomId
    ) {

        Transaction transaction = null;

        try (
                Session session =
                        HibernateUtil
                                .getSessionFactory()
                                .openSession()
        ) {

            transaction =
                    session.beginTransaction();

            Room room =
                    session.get(
                            Room.class,
                            roomId
                    );

            if (room != null) {

                session.remove(
                        room
                );

                System.out.println(
                        "\n================================="
                );

                System.out.println(
                        "ROOM DELETED SUCCESSFULLY"
                );

                System.out.println(
                        "Room Number : "
                                + room.getRoomNumber()
                );

                System.out.println(
                        "================================="
                );

            } else {

                System.out.println(
                        "\nRoom Not Found"
                );
            }

            transaction.commit();

        } catch (Exception e) {

            // SAFE ROLLBACK
            if (transaction != null
                    && transaction.isActive()) {

                transaction.rollback();
            }

            System.out.println(
                    "\nError Deleting Room"
            );

            e.printStackTrace();
        }
    }
}