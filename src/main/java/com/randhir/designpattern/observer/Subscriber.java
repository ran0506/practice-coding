package com.randhir.designpattern.observer;

public interface Subscriber {
    void notify(User user, String msg);
}
