package com.randhir.corejava;

import java.util.Scanner;

public class FibonacciNumberCheck {
    public static void main(String[] args) {
        System.out.println("Enter a number to check fibonacci or not ?");
        Scanner sc=  new Scanner(System.in);
        int num = sc.nextInt();
        int firstNum = 0 ;
        int secondNum = 1 ;
        int thirdNum = 0 ;
        while(thirdNum < num ){
            thirdNum = firstNum +secondNum ;
            firstNum = secondNum ;
            secondNum = thirdNum ;
        }
        if(num == thirdNum){
            System.out.println(num+" is a fibonacci number");
        } else {
            System.out.println(num+" is not a fibonacci number");
        }
    }
}
