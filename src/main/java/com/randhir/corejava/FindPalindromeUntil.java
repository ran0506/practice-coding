package com.randhir.corejava;

import java.util.Scanner;

public class FindPalindromeUntil {
    public static void main(String[] args) {
        System.out.println("Enter a number to find out the palindrome adding number to reverse of it ");
        Scanner sc = new Scanner(System.in);
        int number  = sc.nextInt();
        findPalindromeAfterSum(number);
    }

    private static void findPalindromeAfterSum(int number) {
        if(isPalindromeNumber(number)){
            System.out.println("The number "+number+" is already a palindrome number");
        } else {
            while(!isPalindromeNumber(number)){
                int sum = 0;
                int reverse = reverseNumber(number) ;
                sum = number + reverse;
                System.out.println(number+" + "+reverse+" = "+sum);
                number = sum ;
            }
        }
    }

    private static boolean isPalindromeNumber(int number) {
        int reverseNumber = reverseNumber(number);
        if (number == reverseNumber){
            return true;
        }
        return false;
    }

    private static int reverseNumber(int number) {
        int reverse = 0;
        int rem;
        while(number != 0){
            rem = number%10 ;
            reverse = reverse*10 + rem;
            number = number/10;
        }
        return reverse;
    }

}
