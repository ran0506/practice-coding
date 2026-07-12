package com.randhir.designpattern.observer;

public class NotificationClient {
    public static void main(String[] args) {
        // Create user
        User user = new User("user@example.com", "+1234567890", "device_token_123");

        // Create Notification Manager (Subject)
        SubscriptionManager manager = new SubscriptionManager();

        // Create subscribers using factory
        Subscriber emailSubscriber = SubscriberFactory.getSubscriber("Email");
        Subscriber smsSubscriber = SubscriberFactory.getSubscriber("Sms");
        Subscriber pushNotificationSubscriber = SubscriberFactory.getSubscriber("Push");

        // add subscribers
        manager.addSubscriber(emailSubscriber);
        manager.addSubscriber(smsSubscriber);
        manager.addSubscriber(pushNotificationSubscriber);

        // Send notification to all
        manager.notifySubscribers(user, "Welcome to our service!");
        System.out.println("--------------- Send message to only sms and email subscribers -------------");
        manager.removeSubscriber(pushNotificationSubscriber);
        manager.notifySubscribers(user, "Thanks to All Email And Sms Subscribers");
    }
}
