package Lecture_14.Assignments;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Q3 {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Runnable task = () -> {
            System.out.println("Processing employee record...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Future<String> future = executor.submit(task, "Employee Processed Successfully");

        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Employee processing was interrupted.");
        } catch (ExecutionException e) {
            System.out.println("Employee processing failed: " + e.getCause().getMessage());
        } finally {
            executor.shutdown();
        }
    }
}
