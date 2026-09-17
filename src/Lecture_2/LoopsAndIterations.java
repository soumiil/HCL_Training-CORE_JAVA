package Lecture_2;

import java.util.Scanner;

public class LoopsAndIterations {
    public static void main(String[] args) {
        // for (int i = 1; i <= 5; i++) {
        //     System.out.print(i + " ");
        // }
        // System.out.println();

        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter number: ");
        // int num = sc.nextInt();
        // for (int i = 1; i <= 10; i++) {
        //     System.out.println(num + " x " + i + " = " + i * num);
        // }

        // System.out.print("Enter a number: ");
        // int n = sc.nextInt();
        // int i = 0;
        // while(i <= n) {
        //     if(i % 2 == 0) {
        //         System.out.print(i + " ");
        //     }
        //     i++;
        // }

        // int n;
        // do {
        //     System.out.print("Enter a +ve number: ");
        //     n = sc.nextInt();
        // } while(n < 0);
        // System.out.println("You entered a valid +ve number");

        sc.close();

        for(int i = 0; i < 10; i++) {
            if(i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
    }
}
