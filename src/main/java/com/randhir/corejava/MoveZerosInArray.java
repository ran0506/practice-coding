package com.randhir.corejava;

import java.util.Arrays;
import java.util.Comparator;

public class MoveZerosInArray {
    public static void main(String[] args) {
        int[] inputArray = { 2, 5, 0, 8, 0 , 1, 0, 0, 9, 3};

        shiftZerosInEndOfArray(inputArray);
        shiftZerosInStartingOfArray(inputArray);

        Arrays.sort(inputArray);
        System.out.println("Zeros in starting of array  with sorting: "+Arrays.toString(inputArray));
        Integer[] integers = new Integer[]{ 2, 5, 0, 8, 0 , 1, 0, 0, 9, 3};
        Comparator<Integer> compareInt = (o1, o2) -> o2 - o1;
        Arrays.sort(integers,compareInt);
        System.out.println("Zeros in ending of array with sorting : "+Arrays.toString(integers));

    }

    private static void shiftZerosInEndOfArray(int[] array) {
        int counter=0;
        for(int i = 0 ; i< array.length; i++) {
            if(array[i] != 0)
            array[counter++] =array[i];
        }
        while(counter < array.length){
            array[counter++] = 0;
        }
        System.out.println("The modified array with zeros in end : "+ Arrays.toString(array));
    }

    private static void shiftZerosInStartingOfArray(int[] array) {
        int counter=array.length-1;
        for(int i = array.length-1 ; i >= 0; i--) {
            if(array[i] != 0)
                array[counter--] = array[i];
        }
        while(counter >= 0){
            array[counter--] = 0;
        }
        System.out.println("The modified array with zeros in starting : "+ Arrays.toString(array));
    }
}
