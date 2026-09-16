package com.java.learn.Lecture_1;

public class Functions {
    public static void main(String[] args) {
        Functions obj = new Functions();
        obj.fun();

        foo();
    }

    void fun() {
        System.out.println("Hello world!");
    }

    static void foo() {
        System.out.println("Hello from static method");
    }
}
