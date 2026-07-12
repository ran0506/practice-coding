package com.randhir.multithreading;

import java.util.logging.Logger;

/**
 * Demonstrates printing even and odd numbers from an array using two threads.
 * The "Even" thread prints even numbers, and the "Odd" thread prints odd numbers,
 * synchronizing on a shared Printer object to ensure correct order and avoid race conditions.
 */
public class PrintEvenOdd {
    /**
     * Main method to start the even and odd printing threads.
     * @param ignoredArgs command-line arguments (not used)
     */
    public static void main(String[] ignoredArgs) {
        int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Printer printer = new Printer(arr);
        Thread even = new Thread(printer::printEven,"Even");
        Thread odd = new Thread(printer::printOdd,"Odd");
        even.start();
        odd.start();
    }
}

/**
 * Printer class responsible for printing even and odd numbers from an array
 * using synchronized methods to coordinate between two threads.
 */
class Printer {
    private static final Logger logger = Logger.getLogger(Printer.class.getName());
    private final int[] arr;
    private volatile int count;

    /**
     * Constructs a Printer with the given array.
     * @param arr the array of integers to print
     */
    public Printer(int[] arr) {
        this.arr = arr;
        this.count = 0;
    }

    /**
     * Prints even numbers from the array in order.
     * Waits if the current number is not even, and notifies the other thread after printing.
     * This method should be run by the "Even" thread.
     */
    public synchronized void printEven() {
        while (count < arr.length) {
            if (arr[count] % 2 == 0) {
                logger.info(Thread.currentThread().getName() + " " + arr[count]);
                count++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    logger.warning("Thread interrupted: " + e.getMessage());
                    break;
                }
            }
        }
    }

    /**
     * Prints odd numbers from the array in order.
     * Waits if the current number is not odd, and notifies the other thread after printing.
     * This method should be run by the "Odd" thread.
     */
    public synchronized void printOdd() {
        while (count < arr.length) {
            if (arr[count] % 2 == 1) {
                logger.info(new StringBuilder().append(Thread.currentThread().getName()).append(" ").append(arr[count]).toString());
                count++;
                notifyAll();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    logger.warning("Thread interrupted: " + e.getMessage());
                    break;
                }
            }
        }
    }
}
