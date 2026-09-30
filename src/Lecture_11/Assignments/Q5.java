package Lecture_11.Assignments;

import java.util.*;

public class Q5 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("name1", "name2", "name3"));
        list.stream().map(name -> name.toUpperCase()).forEach(name -> System.out.println(name));
    }
}
