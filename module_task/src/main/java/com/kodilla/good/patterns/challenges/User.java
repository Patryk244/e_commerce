package com.kodilla.good.patterns.challenges;

public class User {
    private String username;
    private String surname;

    public User(String username, String surname) {
        this.username = username;
        this.surname = surname;
    }

    public String getUsername() {
        return username;
    }

    public String getSurname() {
        return surname;
    }
}
