package Lecture_13;

import java.util.concurrent.*;

public class ConcurrencyEssentials {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread A: " + i);
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread B: " + i);
            }
        });

        t1.start();
        t2.start();

        try(ExecutorService executor = Executors.newFixedThreadPool(2)) {
            for (int i = 0; i < 5; i++) {
                int taskId = i;
                executor.execute(() -> {
                    System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
                });
            }
        }
    }
}

/*
 * Concurrency Essentials
 * 
 * 1. Multithreading
 * We are creating multiple threads and assigning them multiple
 * task.
 * 
 * CONTEXT SWITCHING:
 * It is a process when the cpu pauses the process of the
 * execution of one thread and switches to another thread,
 * saving the current thread execution state and restoring
 * the next thread state.
 * 
 * EXECUTOR FRAMEWORK
 * 
 */