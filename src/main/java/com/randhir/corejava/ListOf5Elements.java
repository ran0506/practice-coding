package com.randhir.corejava;

import java.util.ArrayList;

public class ListOf5Elements {
    public static void main(String[] args) {
        MyList myList = new MyList();
        for(int i =1; i <= 10 ;i++){
            myList.add(i);
        }
        System.out.println(myList);;
    }
}

class MyList extends ArrayList<Integer>{

    @Override
    public boolean add(Integer o) {
        if(this.size() < 5) {
            return super.add(o);
        }
        return false;
    }
}
