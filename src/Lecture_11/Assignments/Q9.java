package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.List;

public class Q9 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(90,68,10,13, 11));
        list.stream().sorted().forEach(System.out::println);
    }
}
