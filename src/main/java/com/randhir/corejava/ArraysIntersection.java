package com.randhir.corejava;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class ArraysIntersection {
    public static void main(String[] args) {
        String[] s1 = {"ONE", "TWO", "THREE", "FOUR", "FIVE", "FOUR"};
        String[] s2 = {"THREE", "FOUR", "FIVE", "SIX", "SEVEN", "FOUR"};

        Set<String> arraySet1 =  new LinkedHashSet<>(Arrays.asList(s1));
        Set<String> arraySet2 =  new LinkedHashSet<>(Arrays.asList(s2));

        arraySet1.retainAll(arraySet2);

        System.out.println("Common Elements are "+arraySet1);

        //Second way
        Set<String> commonElementsSet = new LinkedHashSet<>();

        for(int i=0;i<s1.length-1;i++){
            for(int j=0;j<s2.length-1;j++){
                if(s1[i]==s2[j]){
                    commonElementsSet.add(s1[i]);
                }
            }
        }
        System.out.println("Second Brut force way : Common Elements are "+commonElementsSet);
    }
}
