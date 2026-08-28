package com.amigoscode.user;

import java.util.Objects;
import java.util.UUID;

public class User {
    private UUID userID;
    private String fullName;
    private int age;

    public User(UUID userID, String fullName, int age) {
        this.userID = userID;
        this.fullName = fullName;
        this.age = age;
    }

    // ── getters & setters ──────────────────────────────────────────
    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // ── object methods ─────────────────────────────────────────────
    @Override
    public String toString() {
        return "User{" +
                "userID=" + userID +
                ", firstName='" + fullName + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        User user = (User) object;
        return age == user.age
                && Objects.equals(userID, user.userID)
                && Objects.equals(fullName, user.fullName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userID, fullName, age);  // ← now consistent with equals
    }
}
