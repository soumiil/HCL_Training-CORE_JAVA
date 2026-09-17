package Lecture_2.Assignments;

import java.util.Scanner;

public class Q11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter num: ");
        int n = sc.nextInt();
        int numCopy = n;
        int res = 0;

        while(n > 0) {
            int rem = n % 10;
            res = res * 10 + rem;
            n /= 10;
        }

        System.out.println(res == numCopy);

        sc.close();
    }
}
