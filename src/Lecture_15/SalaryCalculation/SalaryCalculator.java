package Lecture_15.SalaryCalculation;

public class SalaryCalculator {
    private static final int MONTHS_IN_YEAR = 12;

    public double calculateAnnualSalary(double[] monthlySalaries) {
        if (monthlySalaries == null || monthlySalaries.length != MONTHS_IN_YEAR) {
            throw new IllegalArgumentException("Exactly 12 monthly salaries are required.");
        }

        double annualSalary = 0;
        for (double monthlySalary : monthlySalaries) {
            if (!Double.isFinite(monthlySalary) || monthlySalary < 0) {
                throw new IllegalArgumentException("Monthly salaries must be valid, non-negative numbers.");
            }
            annualSalary += monthlySalary;
        }

        return annualSalary;
    }
}