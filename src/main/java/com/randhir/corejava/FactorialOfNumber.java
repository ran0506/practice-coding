package com.randhir.corejava;

public class FactorialOfNumber {
    public static void main(String[] args) {
        int number = 5 ;
        System.out.println("Factorial of 5 : "+findFactorial(number));
        System.out.println("Factorial of 5 using recursion method : "+findFactorialUsingRecursion(number));
    }

    private static int findFactorialUsingRecursion(int number) {
        if(number == 1){
            return 1;
        }
        return number * findFactorialUsingRecursion(number -1 );
    }

    private static int findFactorial(int number) {
        int factorial = 1;
        for(int i=1;i<=number;i++){
            factorial = factorial*i;
        }
        return factorial ;
    }
}
