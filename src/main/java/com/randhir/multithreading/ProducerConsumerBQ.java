package com.randhir.multithreading;

import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerBQ {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(5);
        Producer producer = new Producer(queue);
        Consumer consumer = new Consumer(queue);
        Thread producerThread = new Thread(producer, "Producer");
        Thread consumerThread = new Thread(consumer, "Consumer");
        producerThread.start();
        consumerThread.start();
    }
}

class Producer implements Runnable {

    private BlockingQueue<String> queue;

    public Producer(BlockingQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        List<String> messages = List.of("Hi", "Hello", "How are you", "I am fine and You ?", "i am also good.");
        int i = 0;
        while (true) {
            try {
                if (i < 5) {
                    String message = messages.get(i++);
                    queue.put(message);
                    System.out.println(Thread.currentThread().getName() + " -> " + message);
                }
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class Consumer implements Runnable {

    private BlockingQueue<String> queue;

    public Consumer(BlockingQueue queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
                String message = queue.take();
                System.out.println(Thread.currentThread().getName() + " -> " + message);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
