package com.randhir.corejava;

import java.util.Scanner;

public class ReverseWordsOfSentence {
    public static void main(String[] args) {
        System.out.println("Enter the sentence to reverse its words");
        Scanner sc = new Scanner(System.in);
        String inputString = sc.nextLine();
        String reverseString = "";
        String[] words= inputString.split(" ");
        for(String word : words){
            StringBuilder reverseWord = new StringBuilder(word).reverse();
            reverseString = reverseString.concat(reverseWord.append(" ").toString());
        }

        System.out.println("New Sentence after reversing of words : "+reverseString);
    }
}
