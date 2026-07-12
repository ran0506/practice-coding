package com.randhir.corejava;

import java.util.Scanner;

public class MagicNumber {
    public static void main(String[] args) {
        System.out.println("Enter a number to check magic number ?");
        Scanner sc = new Scanner(System.in);
        String number = sc.next();
        checkMagicNumber(Integer.parseInt(number));
        checkMagicNumberAnotherWay(Integer.parseInt(number));
        // magic number is a number whose recursive sum of digits is equal to 1.
    }

    private static void checkMagicNumberAnotherWay(int number) {
        if(number%9 == 1){
            System.out.println("The number "+ number + " is magic number");
        } else{
            System.out.println("The number "+ number + " is not a magic number");
        }
    }

    private static void checkMagicNumber(int number) {
        int num = number;
        int sum = 0;
        while (sum >= 10 || num > 0) {
            if (num == 0) {
                num = sum;
                sum = 0;
            }
            sum += num % 10;
            num = num / 10;
        }

        if(sum==1){
            System.out.println("The number "+ number + " is magic number");
        } else{
            System.out.println("The number "+ number + " is not a magic number");
        }
    }
}
