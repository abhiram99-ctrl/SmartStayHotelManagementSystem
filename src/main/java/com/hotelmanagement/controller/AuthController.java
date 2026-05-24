package com.hotelmanagement.controller;

import com.hotelmanagement.entity.User;
import com.hotelmanagement.service.AuthService;

public class AuthController {

    private final AuthService authService =
            new AuthService();

    // REGISTER USER
    public void register(
            User user
    ) {

        authService.registerUser(
                user
        );
    }

    // LOGIN USER
    public User login(
            String email,
            String password
    ) {

        return authService.loginUser(
                email,
                password
        );
    }

    // VIEW PROFILE
    public void viewProfile(
            User user
    ) {

        authService.viewProfile(
                user
        );
    }

    // UPDATE PROFILE
    public void updateProfile(
            User user,
            String name,
            String phone
    ) {

        authService.updateProfile(
                user,
                name,
                phone
        );
    }

    // LOGOUT
    public void logout(
            String email
    ) {

        authService.logoutUser(
                email
        );
    }
}