package com.randhir.designpattern.observer;

public class User {
    private String email;
    private String phoneNumber;
    private String deviceToken;

    public User(String email, String phoneNumber, String deviceToken) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.deviceToken = deviceToken;
    }

    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDeviceToken() { return deviceToken; }
}

