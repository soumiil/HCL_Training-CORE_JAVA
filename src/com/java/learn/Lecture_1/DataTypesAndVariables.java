package com.java.learn.Lecture_1;

public class DataTypesAndVariables {
    public static void main(String[] args) {
        // Primitive
        int a = 1;
        float b = 10.1f;
        double c = 10.2;
        char d = 'A';
        boolean e = true;
        byte f = 1;
        short g = 1;
        String s = "Hello";
        var v = 10;
        var x = "Hello";

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(s);
        System.out.println(v);
        System.out.println(x);

        // Strings
        String fName = "Soumil";
        String lName = "Agarwal";
        System.out.println("My name: " + fName + " " + lName);

        // Identifiers
        boolean isTrue = true;
        boolean isFalse = false;
        System.out.println("True identifier: " + isTrue);
        System.out.println("False identifier: " + isFalse);

        // Constants
        final int num = 4;
        System.out.println("Value of num: " + num);
    }
}

/**
 * DataTypesAndVariables - class identifier
 * main - method identifier
 * args - parameter identifier
 * num - variable identifier
 */