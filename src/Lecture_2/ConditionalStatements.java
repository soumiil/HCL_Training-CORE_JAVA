package Lecture_2;

import java.util.Scanner;

public class ConditionalStatements {
    public static void main(String[] args) {
        // int num_1 = 10;
        // if (num_1 > 0) {
        //     System.out.println("The num is positive");
        // }

        // int num_2 = -1;
        // if (num_2 > 0) {
        //     System.out.println("The number is positive");
        // } else {
        //     System.out.println("This number is negative");
        // }

        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter your score: ");
        // int marks = sc.nextInt();
        // System.out.print("Grade: ");
        // if(marks >= 90) {
        // System.out.println("A");
        // } else if(marks >= 75 && marks < 90) {
        // System.out.println("B");
        // } else if(marks >= 50 && marks < 75) {
        // System.out.println("C");
        // } else if(marks >= 30 && marks < 50) {
        // System.out.println("D");
        // } else {
        // System.out.println("F");
        // }

        // System.out.print("Enter day number: ");
        // int day = sc.nextInt();
        // switch (day) {
        //     case 1:
        //         System.out.println("Monday");
        //         break;
        //     case 2:
        //         System.out.println("Tuesday");
        //         break;
        //     case 3:
        //         System.out.println("Wednesday");
        //         break;
        //     case 4:
        //         System.out.println("Thursday");
        //         break;
        //     case 5:
        //         System.out.println("Friday");
        //         break;
        //     case 6:
        //         System.out.println("Saturday");
        //         break;
        //     case 7:
        //         System.out.println("Sunday");
        //         break;
        //     default:
        //         System.out.println("Invalid day number entered.");
        //         break;
        // }

        // System.out.print("Enter your age: ");
        // int age = sc.nextInt();
        // if(age >= 18 && age <= 100) {
        //     System.out.println("You can vote!");
        // } else {
        //     System.out.println("You cannot vote.");
        // }

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a > b || a > c) {
            System.out.println("a is greater");
        }

        sc.close();
    }
}
