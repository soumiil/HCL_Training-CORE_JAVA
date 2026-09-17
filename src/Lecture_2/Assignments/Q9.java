package Lecture_2.Assignments;

import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter nums: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print("Enter op (1 -> +, 2 -> -, 3 -> /, 4 -> *): ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.println(a + b);
                break;
            case 2:
                System.out.println(a - b);
                break;
            case 3:
                try {
                    System.out.println(a / b);
                } catch(Exception e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 4:
                System.out.println(a * b);
                break;
            default:
                break;
        }

        sc.close();
    }
}
