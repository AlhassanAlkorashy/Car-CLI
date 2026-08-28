package com.amigoscode.user;

import java.util.UUID;

public class UserDAO {

    private static final User[] ALL_USERS = {
            new User(UUID.fromString("10020003-0000-0000-0000-000000000001"), "Adam Mustafa", 29),
            new User(UUID.fromString("10020003-0000-0000-0000-000000000002"), "Omar Ibrahim", 21),
            new User(UUID.fromString("10020003-0000-0000-0000-000000000003"), "Yusuf Mahmud", 37),
            new User(UUID.fromString("10020003-0000-0000-0000-000000000004"), "Zaid Alsayed", 53),
            new User(UUID.fromString("10020003-0000-0000-0000-000000000005"), "Bassem Yazid", 45)
    };

    public User[] getAllUsers() {
        return ALL_USERS;
    }

    public User getUserByID(UUID userID) {
        for (User user : ALL_USERS) {
            if (user.getUserID().equals(userID)) {
                return user;
            }
        }
        return null;
    }
}
