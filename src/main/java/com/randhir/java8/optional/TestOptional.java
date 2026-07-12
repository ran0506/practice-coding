package com.randhir.java8.optional;

import java.util.Optional;

public class TestOptional {
    public static void main(String[] args) {
        Optional<String> name1 = getName(1);
        Optional<String> name2 = getName(2);
        name1.ifPresent(System.out::println);
        name2.ifPresent(System.out::println);
        System.out.println(name1.orElse("DefaultName1"));
        System.out.println(name2.orElse("DefaultName2"));
        System.out.println(name2.orElseGet(() -> getName(1).get()));
    }

    private static Optional<String> getName(int i){
        // assume name is coming from DB
        String name = i == 1 ? "Ram" : null;
        return Optional.ofNullable(name); // OR Optional.empty()
    }
}
