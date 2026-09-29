package Lecture_10;

import java.util.*;
import java.util.function.*;

public class FunctionalProgramming {
    public static void main(String[] args) {
        Predicate<Integer> p = new CheckEven();
        System.out.println(p.test(2));

        // check odd
        p = n -> n % 2 != 0;
        System.out.println(p.test(5));

        p = new CheckOdd();
        p.test(2);

        IntFunction<Integer> f1 = (x) -> x * x;
        System.out.println(f1.apply(10));

        DoubleSupplier s1 = () -> Math.random();
        System.out.println(s1.getAsDouble());

        PrintName pn = (s) -> System.out.println(s);
        pn.print("Hello World");

        PrintName phcl = (s) -> System.out.println(s);
        phcl.print("HCL");

        GreatestNumber maxOf2Nums = (a, b) -> System.out.println(Math.max(a, b));
        maxOf2Nums.maximum(10, 20);

        PrintEvenOrOdd p3 = (x) -> {
            if (x % 2 == 0) {
                System.out.println(x + " is Even");
            } else {
                System.out.println(x + " is Odd");
            }
        };

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a num to check even or odd: ");
            int x = sc.nextInt();
            p3.printEvenOrOdd(x);
        }

        Function<Integer, Integer> square = (x) -> x * x;
        System.out.println("Function interface: " + square.apply(10));

        Consumer<Integer> consume = (x) -> System.out.println("Consumer: " + x);
        consume.accept(10);

        Supplier<String> supplier = () -> "Supplier: Hello";
        System.out.println(supplier.get());

        Calculator c = (a, b) -> a + b;
        System.out.println("Calculator functional interface: " + (c.calculate(10, 20)));
        c = (a, b) -> a * b;
        System.out.println("Calculator functional interface: " + (c.calculate(10, 20)));
    }
}

@FunctionalInterface
interface Calculator {
    int calculate(int x, int y);
}

@FunctionalInterface
interface PrintName {
    void print(String s);
}

@FunctionalInterface
interface GreatestNumber {
    void maximum(int a, int b);
}

@FunctionalInterface
interface PrintEvenOrOdd {
    void printEvenOrOdd(int x);
}

class PrintHCL implements PrintName {
    @Override
    public void print(String s) {
        System.out.println(s);
    }
}

class CheckEven implements Predicate<Integer> {
    @Override
    public boolean test(Integer t) {
        return t % 2 == 0;
    }
}

class CheckOdd implements Predicate<Integer> {
    @Override
    public boolean test(Integer t) {
        return t % 2 != 0;
    }
}

/**
 * Functional programming is a style where we solve
 * problems by using functions to process data and
 * process result, rather than mainly changing the state
 * of objects.
 * 
 * As we know java is object oriented programming language
 * so functional programming runs through:
 * 1. Lambda expression
 * 2. Fuctional interface.
 * 3. Method reference
 * 4. Stream API
 * 
 * There are four main functional interfaces
 * 1. Predicate - It takes input and return a boolean - method - boolean test()
 * 2. funciton - it takes input and map it to - method - R apply(T var)
 * 3. consumer - it takes input and returns void - method - void apply()
 * 4. supplier - it takes no input and return an output - method - T get()
 * 
 * 
 * Primitive Functional Interface
 * - Most use primitive functional interfaces are: int (+short, +byte), long,
 * double (+float)
 * 
 * 
 * Method reference:
 * it is a compact, shorthand syntax used to point directly
 * to an existing method without executing it.
 */