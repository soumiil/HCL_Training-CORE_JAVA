package Lecture_2.Assignments;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        
        System.out.print("Enter the no.: ");
        int n = sc.nextInt();

        int res = 0;

        while(n > 0) {
            int rem = n % 10;
            res = res * 10 + rem;
            n /= 10;
        }

        System.out.println(res);

        sc.close();
    }
}
