package com.randhir.corejava;

import java.util.ArrayList;
import java.util.List;

public class FindLeaders {
    public static void main(String[] args) {
        int[] numbers = { 11,3,9,8,7,3,5,2} ;
        List<Integer> leaders = new ArrayList<>();
        int leader;
        for(int i=numbers.length-1;i>0;i--){
            leader = numbers[i];
            while(leader > numbers[i]){
                i--;
            }

        }
    }
}
