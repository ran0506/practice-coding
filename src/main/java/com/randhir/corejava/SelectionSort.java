package com.randhir.corejava;

public class SelectionSort {
    public static void main(String[] args)
    {
        selectionSort(new int[] {45, 84, 101, 62, 12, 45});

        selectionSort(new int[] {62, -45, 14, 8, -52, 45});

        selectionSort(new int[] {21, 12, 56, -48, 15, 45});
    }

    private static void selectionSort(int[] array) {
        for(int i=0;i<array.length;i++){
            int temp , smallestElemPos ;
            for(int j=i+1; j<array.length; j++){
                smallestElemPos=i;
                if(array[j]<array[i]){
                    smallestElemPos = j ;
                }
                temp = array[i];
                array[i] = array[smallestElemPos];
                array[smallestElemPos] = temp;
            }
        }
        System.out.print("The sorted elements are ");
        for(int i = 0; i<array.length; i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
}
