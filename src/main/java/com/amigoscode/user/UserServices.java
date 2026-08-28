package com.amigoscode.user;

import java.util.UUID;

public class UserServices {

    private static final UserDAO userDAO = new UserDAO();

    public static User[] getAllUsers() {
        return userDAO.getAllUsers();
    }

    public static User getUserByID(UUID userID) {
        return userDAO.getUserByID(userID);
    }
}

