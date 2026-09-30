package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.List;

public class Q11 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100, 1, 2, 3));
        list.stream().skip(5).limit(5).forEach(num -> System.out.println(num));
    }
}
