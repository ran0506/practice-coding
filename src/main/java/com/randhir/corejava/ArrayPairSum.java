package com.randhir.corejava;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

public class ArrayPairSum {
    public static void main(String[] args)
    {
       // findThePairs(new int[] {4, 6, 5, -10, 8, 5, 20}, 10);

       // findThePairs(new int[] {4, -5, 9, 11, 25, 13, 12, 8}, 20);

       // findThePairs(new int[] {12, 13, 10, 15, 8, 40, -15}, 25);

       // findThePairs(new int[] {12, 23, 10, 41, 15, 38, 27}, 50);

        //SubArrayWhoseSumIsNumber(new int[] {5, 6, 4, -10, 20, 5, 8}, 10);

        SubArraySize3WhoseSumIsNumber(new int[] {20, 4, 7, 9, 5, 10, 8, 2}, 20);
    }

    private static void findThePairs(int[] inputArray, int sum) {
        Arrays.sort(inputArray);
        int i=0;
        int j=inputArray.length - 1;
        while(i<j){
            if(inputArray[i]+inputArray[j] == sum){
                System.out.println(inputArray[i]+" + "+inputArray[j]+" = "+sum);
                i++;
                j--;
            } else if(inputArray[i]+inputArray[j] > sum){
                j--;
            } else if(inputArray[i]+inputArray[j] < sum){
                i++;
            }
        }
    }

    private static void SubArrayWhoseSumIsNumber(int[] inputArray, int number) {
        int start =0;
        int sum = inputArray[0];
        for(int i=1;i<inputArray.length;i++){
            sum = sum+inputArray[i];
            while(sum > number && start < i){
                sum = sum - inputArray[start];
                start++;
            }
            if(sum == number)
            {
                System.out.println("Below is continuous sub array of "+Arrays.toString(inputArray)+" whose sum is "+number+" is ");

                for (int j = start; j <= i; j++)
                {
                    System.out.print(inputArray[j]+" ");
                }
                System.out.println();
            }
        }
    }

    private static void SubArraySize3WhoseSumIsNumber(int[] array, int num) {
        int start=0;
        int sum =array[0]+array[1];
        for(int i=2;i< array.length;i++){
            sum = sum+array[i];
            while(sum > num &&  start < i){
                sum = sum - array[start];
                start++;
            }
            if(sum == num && (i-start)==2){
                System.out.println("Below is continuous sub array of "+Arrays.toString(array)+" whose sum is "+num+" is ");
                for(int j=start ; j<=i ; j++){
                    System.out.print(array[j]+" ");
                }
                System.out.println();
            }
        }
    }

}
