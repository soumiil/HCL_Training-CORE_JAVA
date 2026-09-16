package com.java.learn.Lecture_1;

import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World...");

        // user input
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        a = sc.nextInt();
        System.out.print("Enter b: ");
        b = sc.nextInt();
        System.out.println("sum: " + (a + b));
        System.out.println("product: " + (a * b));
        System.out.println("subtraction: " + (a - b));
        try {
            System.out.println("division: " + (a / b));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
