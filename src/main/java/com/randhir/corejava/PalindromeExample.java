package com.randhir.corejava;

import java.util.Scanner;
import java.util.stream.IntStream;

public class PalindromeExample {
    public static void main(String[] args) {
        boolean isPalindrome = true;
        System.out.println("Enter word/number/sentence to find out palindrome status ?");
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();
        String str = inputString.replaceAll("\\s+","").toLowerCase();
        char[] chars = str.toCharArray();
        int start = 0;
        int end = chars.length-1;
        while(start <= end){
            if(chars[start] != chars[end]){
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        //isPalindrome = isPalindromeUsingRecursion(str);

        //isPalindrome = IntStream.range(0,str.length()/2).noneMatch(i-> str.charAt(i) != str.charAt(str.length()-1-i));

        if(isPalindrome){
            System.out.println(inputString+" -> palindrome");
        } else {
            System.out.println(inputString+" -> Not palindrome");
        }
    }

    public static boolean isPalindromeUsingRecursion(String str){
        if(str.length()<2){
            return true;
        } else{
            if(str.charAt(0) != str.charAt(str.length()-1)){
                return false;
            }else{
                return isPalindromeUsingRecursion(str.substring(1,str.length()-1));
            }
        }
    }
}
