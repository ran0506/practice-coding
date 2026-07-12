package com.randhir.java8.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String args[]){

        // Different ways of creating streams
        List<String> fruits = Arrays.asList("Banana","Mango","Papaya","Apple","Orange");
        String[] fruitsArray = {"Banana","Mango","Papaya","Apple","Orange"};
        Stream<String> fruitsStream1 = Arrays.stream(fruitsArray);
        Stream<String> fruitsStream2 = Stream.of(fruitsArray);
        Stream<String> fruitsStream3 = fruits.stream();
        Stream<Integer> numsIteration = Stream.iterate(0, num -> num+1).limit(100);
        Stream<Integer> numsGeneration = Stream.generate(() ->(int)(Math.random()*100)).limit(10);

        fruitsStream1.forEach(elem -> System.out.print(elem+","));
        System.out.println();
        fruitsStream2.forEach(elem -> System.out.print(elem+","));
        System.out.println();
        fruitsStream3.forEach(elem -> System.out.print(elem+","));
        System.out.println();
        numsIteration.forEach(elem -> System.out.print(elem+","));
        System.out.println();
        numsGeneration.forEach(elem -> System.out.print(elem+","));
        System.out.println();

        int[] numbers = {1,2,3,4,5,6};
        // Imperative Approach
        System.out.println("[Imperative Approach] The sum of even numbers is "+findSumOfNumsViaImperativeWay(numbers));
        // Declarative Approach
        System.out.println("[Declarative Approach] The sum of even numbers is "+findSumOfNumsViaDeclarativeWay(numbers));
    }

    private static int findSumOfNumsViaDeclarativeWay(int[] numbers) {
        return Arrays.stream(numbers).filter(num -> num%2==0).sum();
    }

    private static int findSumOfNumsViaImperativeWay(int[] numbers) {
        int sum = 0;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%2==0){
                sum+=numbers[i];
            }
        }
        return sum;
    }
}
