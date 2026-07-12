package com.randhir.designpattern.observer;

public class PushNotificationSubscriber implements Subscriber{
    @Override
    public void notify(User user, String msg) {
       PushNotificationService.sendPushNotification(user.getDeviceToken(), msg);
    }
}
