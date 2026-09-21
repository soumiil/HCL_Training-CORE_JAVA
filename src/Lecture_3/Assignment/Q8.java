// package Lecture_3.Assignment;

// import java.util.Scanner;

// public class Q8 {
//     public static void main(String[] args) {
//         Bank bank = new Bank();
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter amount to deposit: ");
//         int amount = sc.nextInt();
//         bank.deposit(amount);
//         System.out.print("Enter amount to withdraw: ");
//         amount = sc.nextInt();
//         bank.withdraw(amount);
//         sc.close();
//     }   
// }

// class Bank {
//     double balance;

//     void withdraw(double amount) {
//         if(amount <= balance) {
//             balance -= amount;
//             System.out.println(amount + " withdrawn");
//             checkBalance();
//         }
//     }

//     void checkBalance() {
//         System.out.println("Balance: " + balance);
//     }

//     void deposit(double amount) {
//         balance += amount;
//         System.out.println(amount + " deposited");
//         checkBalance();
//     }
// }
