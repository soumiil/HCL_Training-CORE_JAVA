package Lecture_2.Assignments;

import java.util.Scanner;

public class Q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        int first = 0;
        int second = 1;
        for(int i=0; i < n; i++) {
            System.out.println(first);
            System.out.println(second);
            int third = second+first;
        }
    }
}
