package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.List;

public class Q12 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30, 35, 36, 11, 12));
        long c = list.stream()
                .filter(num -> num % 5 == 0)
                .count();
        System.out.println(c);
    }
}
