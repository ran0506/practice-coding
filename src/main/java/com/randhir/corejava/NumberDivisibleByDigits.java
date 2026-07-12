package com.randhir.corejava;

import java.util.Scanner;

public class NumberDivisibleByDigits {
    public static void main(String[] args) {
        System.out.println("Enter a number to check whether it is divisible by its digits ?");
        Scanner sc = new Scanner(System.in);
        String number = sc.next();
        boolean isIt = checkNumDivByItsDigits(Integer.parseInt(number));
        if(isIt){
            System.out.println("Number is "+number+" divisible by its each digit (ignore zeros)");
        }else{
            System.out.println("Number is "+number+" not divisible by its digits");
        }

    }

    private static boolean checkNumDivByItsDigits(int number) {
        int num =number;
        while(num>0){
            if(num%10 != 0 && number%(num%10) != 0){
                return false;
            }
            num = num/10;
        }
        return true;
    }
}
