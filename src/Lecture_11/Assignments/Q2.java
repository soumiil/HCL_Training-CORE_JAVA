package Lecture_11.Assignments;

import java.util.*;

public class Q2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 12, 14, 13, 16, 55));
        list.stream().filter(elem -> elem % 2 == 0).forEach(elem -> System.out.println(elem));
    }
}
