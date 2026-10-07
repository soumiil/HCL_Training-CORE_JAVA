package Lecture_14.Assignments;

// import java.util.HashMap;
// import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Q1 {
    public static void main(String[] args) {
        System.out.print("Enter the employee's monthly salary: ");
        int n = 12;
        Double monthlySalary = 0.0;
        // Map<Integer, Double> mp = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Callable<Double> task;
        Future<Double> future;
        while(n > 0) {
            monthlySalary = scanner.nextDouble();
            final Double salary = monthlySalary;
            task = () -> salary * 12;
            future = executor.submit(task);
            n--;
            try {
                System.out.println("Annual salary: " + future.get());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Salary calculation was interrupted.");
            } catch (ExecutionException e) {
                System.out.println("Salary calculation failed: " + e.getCause().getMessage());
            } finally {
                executor.shutdown();
                scanner.close();
            }
        }
    }
}
