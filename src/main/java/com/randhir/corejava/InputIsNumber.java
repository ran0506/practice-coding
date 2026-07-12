package com.randhir.corejava;

import java.util.Scanner;

public class InputIsNumber {
    public static void main(String[] args) {
        System.out.println("Enter the number to check whether it is binary or not ?");
        Scanner sc = new Scanner(System.in);
        String inputNumber = sc.next();
        try {
            int num = Integer.parseInt(inputNumber);
            System.out.println("Input number "+num+" is a Number");
        } catch(NumberFormatException nfe){
            System.out.println("Input number "+inputNumber+" is not a Number");
        }


    }
}
