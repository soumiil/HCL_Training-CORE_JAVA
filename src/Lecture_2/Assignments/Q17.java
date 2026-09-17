package Lecture_2.Assignments;

import java.util.Scanner;

public class Q17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int count = 0;
        while(n > 0) {
            count++;
            n /= 10;
        }

        System.out.println(count);
    }
}
