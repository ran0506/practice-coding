package com.randhir.designpattern.observer;

public class SmsSubscriber implements Subscriber{

    @Override
    public void notify(User user, String msg) {
        SmsNotificationService.sendNotification(user.getPhoneNumber(), msg);
    }
}
