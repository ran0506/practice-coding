package com.randhir.corejava;

import java.util.Scanner;

public class BinaryNumberCheck {
    public static void main(String[] args) {
        System.out.println("Enter the number to check whether it is binary or not ?");
        Scanner sc = new Scanner(System.in);
        String inputNumber = sc.next();
        int num = Integer.parseInt(inputNumber);
        boolean binaryNumber = true;
        if(num != 0 || num != 1){
            while (num > 1){
                int digit = num%10 ;
                if(digit > 1){
                    binaryNumber = false;
                }
                num = num/10;
            }
        }
        if(binaryNumber){
            System.out.println("Number "+inputNumber+" is a binary number");
        } else{
            System.out.println("Number "+inputNumber+" is not a binary number");
        }
    }
}
