package com.randhir.designpattern.observer;

public class EmailNotificationService {

    public static void sendEmail(String emailId, String message) {
        System.out.println("Sending Notification '"+message+"' to email id : "+emailId);
    }
}
