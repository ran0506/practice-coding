package com.randhir.corejava;

import java.text.MessageFormat;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class MultithreadingDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        System.out.println("Available cores : " + Runtime.getRuntime().availableProcessors());
        ExecutorService executorService = Executors.newFixedThreadPool(10);

//        Future<Number> counter = null ;
//        for (int i = 0; i < 1000; i++) {
//            counter = executorService.submit(new AtomicIntTask());
//        }
//        System.out.println("Counter : " + counter.get());

//        for(int i=0;i<1000;i++){
//            executorService.execute(new ThreadLocalTask());
//        }

        for (int i = 0; i < 10; i++) {
            executorService.execute(() -> System.out.println(Singleton.getInstance()));
        }

        executorService.shutdown();
    }
}

class Singleton {
    private static volatile Singleton instance = null;

    private Singleton() {

    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
