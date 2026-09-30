package Lecture_11.Assignments;

import java.util.*;

public class Q10 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Sohan", "Aman"));
        list.stream().sorted().forEach(name -> System.out.println(name));
    }
}
