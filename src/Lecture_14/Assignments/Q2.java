package Lecture_14.Assignments;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Q2 {
    public static void main(String[] args) {
        int[] group1Marks = {78, 85, 90};
        int[] group2Marks = {88, 76, 92};
        int[] group3Marks = {81, 89, 84};

        Callable<Double> group1Task = () -> calculateAverage(group1Marks);
        Callable<Double> group2Task = () -> calculateAverage(group2Marks);
        Callable<Double> group3Task = () -> calculateAverage(group3Marks);

        ExecutorService executor = Executors.newFixedThreadPool(3);
        Future<Double> group1Average = executor.submit(group1Task);
        Future<Double> group2Average = executor.submit(group2Task);
        Future<Double> group3Average = executor.submit(group3Task);

        try {
            System.out.println("Group 1 average: " + group1Average.get());
            System.out.println("Group 2 average: " + group2Average.get());
            System.out.println("Group 3 average: " + group3Average.get());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Marks analysis was interrupted.");
        } catch (ExecutionException e) {
            System.out.println("Marks analysis failed: " + e.getCause().getMessage());
        } finally {
            executor.shutdown();
        }
    }

    private static double calculateAverage(int[] marks) {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.length;
    }
}
