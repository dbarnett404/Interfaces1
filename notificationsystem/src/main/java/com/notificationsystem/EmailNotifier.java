package com.notificationsystem;

public class EmailNotifier implements Notifier {

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending EMAIL: " + message);
    }
}