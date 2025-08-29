package com.kodilla.good.patterns.challenges;

public class SendNotification implements NotificationService {

    @Override
    public void sendNotification(User user, String message) {
        System.out.println("Sending notification for user: " + user.getSurname() + " : " + message);
    }
}
