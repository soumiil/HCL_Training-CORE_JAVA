package Lecture_11.Assignments;

import java.util.*;

public class Q3 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(45, 10, 50, 51, 67, 100));

        list.stream().filter(num -> num > 50).forEach(System.out::println);
    }
}
