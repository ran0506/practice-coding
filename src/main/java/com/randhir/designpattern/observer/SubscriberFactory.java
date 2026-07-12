package com.randhir.designpattern.observer;

public class SubscriberFactory {

    public static Subscriber getSubscriber(String type){
        switch(type.toLowerCase()){
            case "email" : return new EmailSubscriber();
            case "sms" : return new SmsSubscriber();
            case "push" : return new PushNotificationSubscriber();
            default :
                throw new IllegalArgumentException("Unknown Subscriber Type: " + type);
        }
    }
}
