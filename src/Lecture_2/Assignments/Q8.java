package Lecture_2.Assignments;

import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        // no third var
        // a = a + b;
        // b = a - b;
        // a = a - b;
        // System.out.println(a + " " + b);

        int c = a;
        a = b;
        b = c;
        System.out.println(a + " " + b);

        sc.close();
    }
}
