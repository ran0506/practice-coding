package com.randhir.designpattern;

import java.util.List;

public class ProxyPattern {
    public static void main(String[] args) {
        Internet internet = new ProxyInternet();
        internet.connectTo("google.com");
        internet.connectTo("badsite.com");
    }
}

interface Internet {
    void connectTo(String host);
}

class RealInternet implements Internet {

    @Override
    public void connectTo(String host) {
        System.out.println(new StringBuilder("Connected to website ").append(host).append(" successfully !!!"));
    }
}

class ProxyInternet implements Internet {

    private final static List<String> bannedSites = List.of("badsite.com","iamhacker.com","chor.com");
    private final RealInternet realInternet = new RealInternet();

    @Override
    public void connectTo(String host) {
        if(bannedSites.contains(host)){
            System.err.println(new StringBuilder("website : ").append(host).append(", Access Denied !"));
            return;
        }
        realInternet.connectTo(host);
    }
}
