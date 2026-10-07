package Lecture_14;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for(int i = 1; i <= 6; i++) {
            int taskNumber = i;
            executor.submit(() -> {
                System.out.println("Task " + taskNumber + " started by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch(InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("Task " + taskNumber + " completed by " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}
