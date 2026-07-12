package com.randhir.designpattern.observer;

import java.util.ArrayList;
import java.util.List;

public class SubscriptionManager {

    private static final List<Subscriber> subscriberList = new ArrayList<>();

    public void addSubscriber(Subscriber subscriber){
        subscriberList.add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber){
        subscriberList.remove(subscriber);
    }

    public void notifySubscribers(User user, String message){
        for(Subscriber subscriber : subscriberList){
            subscriber.notify(user,message);
        }
    }

}
