package com.randhir.java8Later;

import com.randhir.practice_lombok.Employee;

public class SwitchPatterMatching {
    public static void main(String[] args) {
        System.out.println(findObjectType(Integer.valueOf(5)));
        System.out.println(findObjectType("ShriRam"));
        System.out.println(findObjectType(Employee.builder().build()));
    }

    private static String findObjectType(Object obj){
        return switch(obj) {
            case Integer i -> "%d is Integer Object".formatted(i);
            case String s -> "%s is String Object".formatted(s);
            case Employee e -> "%s is Employee Object".formatted(e);
            default -> "Unknown Type";
        };
    }
}
