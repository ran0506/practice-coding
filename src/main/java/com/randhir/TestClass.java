package com.randhir;

// input str="I am not string", result/output Str = "g ni rts tonmai"

public class TestClass {
    public static void main(String[] args) {

        String str = "I am not string";
        char[] chars = str.toCharArray();

        char[] result = new char[str.length()];
        for(int i=0;i<chars.length;i++){
            if(chars[i] == ' ') {
                result[i]=' ';
            }
        }
        System.out.println(str);
        int j = chars.length-1;
        for(int i=0;i<chars.length;i++){
            if(chars[i] != ' '){
                if(result[j] == ' '){
                    j--;
                }
                result[j] = chars[i];
                j--;
            }
        }
        System.out.println(result);
    }
}
