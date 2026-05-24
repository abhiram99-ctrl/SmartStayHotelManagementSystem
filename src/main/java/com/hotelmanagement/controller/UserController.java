package com.hotelmanagement.controller;

import com.hotelmanagement.entity.User;
import com.hotelmanagement.service.UserService;

public class UserController {

    private final UserService userService =
            new UserService();

    // REGISTER CUSTOMER
    public void registerCustomer(

            String name,
            String email,
            String password,
            String phone
    ) {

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

        user.setRole(
                "CUSTOMER"
        );

        userService.registerUser(
                user
        );
    }

    // LOGIN USER
    public boolean loginUser(

            String email,
            String password
    ) {

        return userService.loginUser(
                email,
                password
        );
    }

    // GET USER BY EMAIL
    public User getUserByEmail(
            String email
    ) {

        return userService.getUserByEmail(
                email
        );
    }

    // VIEW ALL USERS
    public void viewAllUsers() {

        userService.viewAllUsers();
    }

    // DELETE USER
    public void deleteUser(
            int userId
    ) {

        userService.deleteUser(
                userId
        );
    }
}