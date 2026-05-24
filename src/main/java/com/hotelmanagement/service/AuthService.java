package com.hotelmanagement.service;

import com.hotelmanagement.DAO.UserDAO;
import com.hotelmanagement.entity.User;

public class AuthService {

    private final UserDAO userDAO =
            new UserDAO();

    private final AuditService auditService =
            new AuditService();

    // FIXED ADMIN CREDENTIALS
    private static final String ADMIN_EMAIL =
            "admin@smartstay.com";

    private static final String ADMIN_PASSWORD =
            "admin123";

    // REGISTER USER
    public void registerUser(
            User user
    ) {

        // NAME VALIDATION
        if (user.getName() == null
                || user.getName().isBlank()) {

            System.out.println(
                    "\nInvalid Name"
            );

            return;
        }

        // EMAIL VALIDATION
        if (user.getEmail() == null
                || !user.getEmail().contains("@")
                || !user.getEmail().contains(".")) {

            System.out.println(
                    "\nInvalid Email Format"
            );

            return;
        }

        // PASSWORD VALIDATION
        if (user.getPassword() == null
                || user.getPassword().length() < 4) {

            System.out.println(
                    "\nPassword Must Be Minimum 4 Characters"
            );

            return;
        }

        // PHONE VALIDATION
        if (user.getPhone() == null
                || user.getPhone().length() != 10) {

            System.out.println(
                    "\nPhone Number Must Be 10 Digits"
            );

            return;
        }

        // BLOCK ADMIN REGISTRATION
        if (user.getRole()
                .equalsIgnoreCase("ADMIN")) {

            System.out.println(
                    "\nAdmin Registration Not Allowed"
            );

            return;
        }

        // ROLE VALIDATION
        if (!user.getRole().equalsIgnoreCase("CUSTOMER")
                && !user.getRole().equalsIgnoreCase("RECEPTIONIST")) {

            System.out.println(
                    "\nInvalid Role"
            );

            return;
        }

        // CHECK EXISTING USER
        User existingUser =
                userDAO.findUserByEmail(
                        user.getEmail()
                );

        if (existingUser != null) {

            System.out.println(
                    "\nUser Already Exists"
            );

            auditService.logAction(
                    "Duplicate Registration Attempt : "
                            + user.getEmail()
            );

            return;
        }

        // SAVE USER
        userDAO.saveUser(
                user
        );

        // AUDIT LOG
        auditService.logAction(
                "User Registered : "
                        + user.getEmail()
        );

        System.out.println(
                "\nRegistration Successful"
        );

        System.out.println(
                "Welcome "
                        + user.getName()
        );
    }

    // LOGIN USER
    public User loginUser(
            String email,
            String password
    ) {

        // FIXED ADMIN LOGIN
        if (email.equals(ADMIN_EMAIL)
                && password.equals(ADMIN_PASSWORD)) {

            User admin =
                    new User();

            admin.setName(
                    "System Admin"
            );

            admin.setEmail(
                    ADMIN_EMAIL
            );

            admin.setRole(
                    "ADMIN"
            );

            System.out.println(
                    "\nAdmin Login Successful"
            );

            auditService.logAction(
                    "Admin Logged In"
            );

            return admin;
        }

        // NORMAL USER LOGIN
        User user =
                userDAO.findUserByEmail(
                        email
                );

        // USER NOT FOUND
        if (user == null) {

            System.out.println(
                    "\nUser Not Found"
            );

            auditService.logAction(
                    "Failed Login : "
                            + email
            );

            return null;
        }

        // PASSWORD CHECK
        if (!user.getPassword()
                .equals(password)) {

            System.out.println(
                    "\nInvalid Password"
            );

            auditService.logAction(
                    "Wrong Password Attempt : "
                            + email
            );

            return null;
        }

        // LOGIN SUCCESS
        auditService.logAction(
                "User Logged In : "
                        + email
        );

        System.out.println(
                "\nLogin Successful"
        );

        System.out.println(
                "Welcome Back "
                        + user.getName()
        );

        return user;
    }

    // VIEW PROFILE
    public void viewProfile(
            User user
    ) {

        System.out.println(
                "\n===== USER PROFILE ====="
        );

        System.out.println(
                "User ID : "
                        + user.getUserId()
        );

        System.out.println(
                "Name : "
                        + user.getName()
        );

        System.out.println(
                "Email : "
                        + user.getEmail()
        );

        System.out.println(
                "Phone : "
                        + user.getPhone()
        );

        System.out.println(
                "Role : "
                        + user.getRole()
        );
    }

    // UPDATE PROFILE
    public void updateProfile(
            User user,
            String newName,
            String newPhone
    ) {

        // VALIDATE NAME
        if (newName == null
                || newName.isBlank()) {

            System.out.println(
                    "\nInvalid Name"
            );

            return;
        }

        // VALIDATE PHONE
        if (newPhone == null
                || newPhone.length() != 10) {

            System.out.println(
                    "\nPhone Number Must Be 10 Digits"
            );

            return;
        }

        // UPDATE DETAILS
        user.setName(
                newName
        );

        user.setPhone(
                newPhone
        );

        // SAVE UPDATE
        userDAO.updateUser(
                user
        );

        // AUDIT LOG
        auditService.logAction(
                "Profile Updated : "
                        + user.getEmail()
        );

        System.out.println(
                "\nProfile Updated Successfully"
        );
    }

    // LOGOUT USER
    public void logoutUser(
            String email
    ) {

        auditService.logAction(
                "User Logged Out : "
                        + email
        );
        //Admin Email : admin@smartstay.com
        //Password : admin123

        System.out.println(
                "\nLogout Successful"
        );
    }
}