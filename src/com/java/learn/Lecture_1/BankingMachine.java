package com.java.learn.Lecture_1;

import java.util.Scanner;

public class BankingMachine {
    public static void main(String[] args) {
        int balance = 10000;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Press 1 for balance inquiry");
            System.out.println("Press 2 for balance deposit");
            System.out.println("Press 3 for balance withdraw");
            int input = sc.nextInt();
            int deposit;
            int withdraw;

            switch (input) {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;
                case 2:
                    System.out.println("Enter deposit amount: ");
                    deposit = sc.nextInt();
                    if (deposit > 0) {
                        balance += deposit;
                    }
                    System.out.println(deposit + " deposited");
                    System.out.println("Updated balance: " + balance);
                    break;
                case 3:
                    System.out.println("Enter amount to withdraw");
                    withdraw = sc.nextInt();
                    if (withdraw > balance) {
                        balance -= withdraw;
                    }
                    System.out.println(withdraw + " withdrawn");
                    System.out.println("Updated balance: " + balance);
                    break;
                default:
                    break;
            }
        } while (balance > 0);

        sc.close();
    }
}