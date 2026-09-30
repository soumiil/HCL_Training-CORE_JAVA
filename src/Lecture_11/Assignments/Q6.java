package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.List;

public class Q6 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Sohan", "Aman", "Rohan"));
        list.stream()
                .map(name -> name.toLowerCase())
                .filter(name -> name.startsWith("s"))
                .forEach(name -> System.out.println(name));
    }
}
