package com.randhir.java8.streams;

import com.sun.jdi.IntegerType;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class InterviewQuestions {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        //find sum of numbers
        System.out.println("The num of given numbers is "+
                numbers.stream().reduce((sum,num) -> sum+num).get());
        //find sum of numbers
        System.out.println("The Average of given numbers is "+
                numbers.stream().mapToInt(num -> num).average().getAsDouble());

        // find the max and min num from array
        System.out.println("The max number in array is "+numbers.stream().max(Comparator.comparing(Integer::valueOf)).get());
        System.out.println("The min number in array is "+numbers.stream().min(Comparator.comparing(Integer::valueOf)).get());
    }
}
