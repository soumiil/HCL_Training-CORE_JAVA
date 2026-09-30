package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.List;

public class Q7 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10,9,8,11,14));
        list.stream()
        .filter(num -> num > 10)
        .map(num -> num * 2)
        .forEach(num -> System.out.println(num));
    }
}
