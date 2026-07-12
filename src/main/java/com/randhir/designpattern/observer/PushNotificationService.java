package com.randhir.designpattern.observer;

public class PushNotificationService {

    public static void sendPushNotification(String deviceToken, String message){
        System.out.println("Sending Notification '"+message+"' to Device Id : "+deviceToken);
    }
}
