package Lecture_15.SalaryApplication;

import java.util.Scanner;

import Lecture_15.SalaryCalculation.SalaryCalculator;

public class AnnualSalaryMain {
    public static void main(String[] args) {
        double[] monthlySalaries = new double[12];

        try (Scanner scanner = new Scanner(System.in)) {
            for (int month = 0; month < monthlySalaries.length; month++) {
                System.out.printf("Enter salary for month %d: ", month + 1);
                monthlySalaries[month] = scanner.nextDouble();
            }
        }

        SalaryCalculator calculator = new SalaryCalculator();
        double annualSalary = calculator.calculateAnnualSalary(monthlySalaries);
        System.out.printf("Annual salary: %.2f%n", annualSalary);
    }
}