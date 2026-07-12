package com.randhir.corejava;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ConcurrentModificationSimulation {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5);

        // Create a thread pool for concurrent modification
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // Task 1: Iterate over the list using Stream API
        executorService.submit(() -> {
            try {
                list.stream().forEach(i -> {
                    System.out.println("Processing: " + i);
                    try {
                        // Adding a small sleep to simulate processing time
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
            } catch (Exception e) {
                System.out.println("Exception in Stream: " + e);
            }
        });

        // Task 2: Concurrently modify the list
        executorService.submit(() -> {
            try {
                Thread.sleep(150);  // Wait a bit to ensure iteration has started
                System.out.println("Adding element to the list...");
                list.add(6);  // This will cause ConcurrentModificationException
            } catch (Exception e) {
                System.out.println("Exception in Modifier: " + e);
            }
        });

        executorService.shutdown();
    }
}
