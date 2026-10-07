package Lecture_14;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadPool {
    public static void main(String[] args) {
        ExecutorService executer = Executors.newSingleThreadExecutor();

        executer.submit(() -> {
            System.out.println("Task 1 executed by: " + Thread.currentThread().getName());

            try {
                Thread.sleep(2000);
            }catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Task 1 is completed");
        });

        executer.submit(() -> {
            System.out.println("Task 2 executed by: " + Thread.currentThread().getName());

            System.out.println("Task 2 is completed");
            
            try {
                Thread.sleep(2000);
            }catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        });
    }
}
