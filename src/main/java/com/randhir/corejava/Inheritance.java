package com.randhir.corejava;


class A
{
    protected static int i = 10 ;

    public void method1(){
        System.out.println("A class method 1");
    }
}

class B extends A
{
    public void method1(){
        System.out.println("B class method 1");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        A b = new B();
        System.out.println(b.i);
        b.method1();
    }
}


