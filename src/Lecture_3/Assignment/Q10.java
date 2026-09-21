// package Lecture_3.Assignment;

// import java.util.Scanner;

// public class Q10 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter no. of subjects: ");
//         int n = sc.nextInt();
//         for (int i = 1; i <= n; i++) {
//             System.out.print("Enter marks of subject " + i + ": ");
//             sc.nextInt();
//         }
//         sc.close();
//         StudentResult sr = new StudentResult(100, 90);
//         sr.calcResult(n);
//     }
// }

// class StudentResult {
//     double sub1;
//     double sub2;

//     StudentResult(double one, double two) {
//         sub1 = one;
//         sub2 = two;
//     }

//     void calcResult(int n) {
//         double res = ((sub1 + sub2) / n) * 100;
//         if (res >= 90) {
//             System.out.println("A");
//         } else if (res >= 75 && res < 90) {
//             System.out.println("B");
//         } else if (res > 50 && res < 75) {
//             System.out.println("C");
//         } else {
//             System.out.println("Fail");
//         }
//     }
// }
