package Lecture_11.Assignments;

import java.util.*;

public class Q4 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10,20,30));
        list.stream().map(elem -> elem * elem).forEach(System.out::println);
    }
}
