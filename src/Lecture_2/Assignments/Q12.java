package Lecture_2.Assignments;

import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter num: ");
        int n = sc.nextInt();
        sc.close();

        for(int i = 3; i < n; i++) {
            if(n % i == 0) {
                System.out.println("not prime");
                return;
            }
        }
        System.out.println("prime");

    }
}
