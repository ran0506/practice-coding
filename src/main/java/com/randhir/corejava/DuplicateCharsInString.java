package com.randhir.corejava;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateCharsInString {
    public static void main(String[] args) {
        String str = "RajaRamKiJaiHo";

        char[] chars = str.toLowerCase().toCharArray();

        Map<Character,Integer> charCountMap = new LinkedHashMap<>();

        for (char ch : chars){
            if(charCountMap.containsKey(ch)){
                charCountMap.put(ch,charCountMap.get(ch)+1);
            } else{
                charCountMap.put(ch,1);
            }
        }
        charCountMap.forEach((key,value) -> {
            if(value > 1) {
                System.out.println(key + " : "+value);
            }
        });

        System.out.println("<-------------Second method using java 8---------------->");
        findDuplicateCharUsingStreams(str.toLowerCase());
    }

    private static void findDuplicateCharUsingStreams(String str) {
        str.chars().mapToObj(c -> String.valueOf((char)c))
                .collect(Collectors.toMap(s->s, s->1, (s1,s2)->s1+s2))
                .entrySet().stream()
                .filter((Map.Entry e) -> (Integer)e.getValue()>1)
                .forEach((Map.Entry e) -> System.out.println(e.getKey()+" : "+ e.getValue()));

    }
}
