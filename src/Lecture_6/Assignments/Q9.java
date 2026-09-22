package Lecture_6.Assignments;

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age  = sc.nextInt();
        sc.close();
        if(age < 18) {
            throw new ArithmeticException();
        }
    }
}
