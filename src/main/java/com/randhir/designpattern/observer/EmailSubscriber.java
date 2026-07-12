package com.randhir.designpattern.observer;

public class EmailSubscriber implements Subscriber{
    @Override
    public void notify(User user, String msg) {
        EmailNotificationService.sendEmail(user.getEmail(), msg);
    }
}
