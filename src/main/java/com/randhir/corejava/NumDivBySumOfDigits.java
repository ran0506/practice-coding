package com.randhir.corejava;

import java.util.Scanner;

public class NumDivBySumOfDigits {
    public static void main(String[] args) {
        System.out.println("Enter a number to check whether it is divisible by its digits' sum ?");
        Scanner sc = new Scanner(System.in);
        String number = sc.next();
        checkNumDivBySumOfItsDigits(Integer.parseInt(number));
    }

    private static void checkNumDivBySumOfItsDigits(int number) {
        int num =number;
        int sum=0 ;
        while(num>0){
            sum += num % 10;
            num = num/10;
        }
        if(number % sum == 0){
            System.out.println("Number "+number+" is divisible by sum of its digits");
        } else {
            System.out.println("Number "+number+" is not divisible by sum of its digits");
        }
    }
}
