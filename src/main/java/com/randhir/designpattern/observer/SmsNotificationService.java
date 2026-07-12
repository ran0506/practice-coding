package com.randhir.designpattern.observer;

public class SmsNotificationService {

    public static void sendNotification(String phoneNo, String message) {
        System.out.println("Sending Notification '"+message+"' to phone no : "+phoneNo);
    }
}
