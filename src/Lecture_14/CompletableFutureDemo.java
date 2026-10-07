package Lecture_14;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {

    public static void main(String[] args) {

        System.out.println("1. Main starts");

        CompletableFuture<String> future =
                CompletableFuture.supplyAsync(() -> {
                    System.out.println("2. Task is running");
                    return "HELLO";
                });

        System.out.println("3. Future created");

        future.thenAccept(result -> {
            System.out.println("5. Result = " + result);
        });

        System.out.println("4. Main ends");
    }
}