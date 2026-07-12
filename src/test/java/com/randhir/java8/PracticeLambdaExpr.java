package com.randhir.java8;

import java.util.Arrays;
import java.util.Scanner;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

public class PracticeLambdaExpr {

    public static void main(String[] args) {

        System.out.print("Enter few words : ");
        Scanner scanner = new Scanner(System.in);
        String words[] = scanner.nextLine().split("\\s+");
        testPredicate(words);
        System.out.println("\nThe numbers are : 1,2,3,4,5,6,7,8,9");
        testIntPredicate(new int [] {1,2,3,4,5,6,7,8,9});
    }

    private static void testIntPredicate(int[] numbers) {
        IntPredicate evenNumPredicate = (num) -> num%2  == 0 ;
        IntPredicate oddNumPredicate = (num) -> num%2  != 0 ;
        System.out.print("Even Numbers : ");
        Arrays.stream(numbers).filter(num -> evenNumPredicate.test(num)).forEach(num -> System.out.print(num+" "));
        System.out.print("\nOdd Numbers : ");
        Arrays.stream(numbers).filter(num -> oddNumPredicate.test(num)).forEach(num -> System.out.print(num+" "));

    }

    private static void testPredicate(String[] words){
        Predicate<String> predicate = (String str) -> str.toLowerCase().startsWith("s");
        System.out.print("The words stating with letter 'S' : ");
        Arrays.stream(words).filter(word -> predicate.test(word)).forEach(word -> System.out.print(word+" "));
    }
}
