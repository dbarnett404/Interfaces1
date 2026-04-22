package com.notificationsystem;

public class Main {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();
        notifier.sendMessage("Welcome to the course!");
    }
}