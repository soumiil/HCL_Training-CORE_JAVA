package Lecture_11.Assignments;

import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10,20,30,40));
        list.stream().forEach(elem -> System.out.println(elem));
    }
}
