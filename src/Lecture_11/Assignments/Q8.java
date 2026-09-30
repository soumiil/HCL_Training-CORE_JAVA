package Lecture_11.Assignments;

import java.util.*;

public class Q8 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10,10,20,30,40,40));
        list.stream().distinct().forEach(num -> System.out.println(num));
    }
}
