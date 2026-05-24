package com.hotelmanagement.service;

import com.hotelmanagement.DAO.UserDAO;
import com.hotelmanagement.entity.User;

import java.util.List;

public class UserService {

    private final UserDAO userDAO =
            new UserDAO();

    // REGISTER USER
    public void registerUser(
            User user
    ) {

        userDAO.saveUser(
                user
        );

        System.out.println(
                "\nUser Registered Successfully"
        );
    }

    // LOGIN USER
    public boolean loginUser(

            String email,
            String password
    ) {

        User user =
                userDAO.findUserByEmail(
                        email
                );

        // USER EXISTS
        if (user != null) {

            return user.getPassword()
                    .equals(password);
        }

        return false;
    }

    // GET USER BY EMAIL
    public User getUserByEmail(
            String email
    ) {

        return userDAO.findUserByEmail(
                email
        );
    }

    // VIEW ALL USERS
    public void viewAllUsers() {

        List<User> users =
                userDAO.getAllUsers();

        if (users == null
                || users.isEmpty()) {

            System.out.println(
                    "\nNo Users Found"
            );

            return;
        }

        System.out.println(
                "\n===== USER LIST ====="
        );

        for (User user : users) {

            System.out.println(
                    "\nUser ID : "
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
    }

    // DELETE USER
    public void deleteUser(
            int userId
    ) {

        userDAO.deleteUser(
                userId
        );

        System.out.println(
                "\nUser Deleted Successfully"
        );
    }
}