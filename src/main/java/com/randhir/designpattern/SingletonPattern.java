package com.randhir.designpattern;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class Singleton {
    // Volatile ensures that multiple threads handle the instance correctly
    private static volatile Singleton instance;
    // Private constructor prevents instantiation from outside
    private Singleton(){}

    public static Singleton getInstance(){
        if (instance == null) { // First check (no locking)
            synchronized(Singleton.class){
                if(instance == null) { // Second check (with locking)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

public class SingletonPattern {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(10);
        for(int i=0 ; i< 10 ;i++){
            service.submit(() -> {
                //System.out.println(Singleton.getInstance());
                //SingletonEagerEnum.INSTANCE.displayObject();
                SingletonLazyEnum.displayObject();
            });
        }
        service.shutdown();
    }
}

enum SingletonEagerEnum {
    INSTANCE ;
    public void displayObject(){
        System.out.println(INSTANCE);
    }
}

// Best way to create Singleton Object in Java
class SingletonLazyEnum {
    private SingletonLazyEnum(){}

    private static class SingletonEnum {
        private static final SingletonLazyEnum INSTANCE = new SingletonLazyEnum();
    }

    public static void displayObject(){
        System.out.println(SingletonEnum.INSTANCE);
    }
}

