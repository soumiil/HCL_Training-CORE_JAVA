package Lecture_11;

import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.*;

public class StreamsInJava {
    public static void main(String[] args) {
        List<Integer> list_1 = new ArrayList<>(List.of(10000, 20000, 25000, 15000, 5000, 8000));
        Stream<Integer> stream = list_1.stream();
        stream = stream.filter(num -> num > 10000);
        stream = stream.map(num -> num / 2);
        stream.forEach(System.out::println);

        System.out.println();

        List<String> names = new ArrayList<>(List.of("name1", "name2", "name3"));
        List<String> upperNames = names.stream().map(name -> name.toUpperCase().trim()).toList();
        System.out.println(upperNames);

        // flat map
        List<List<String>> listOfList = new ArrayList<>(List.of(
                List.of("hello", "world"),
                List.of("this", "is", "list")));
        List<String> li_2 = listOfList.stream()
                .flatMap(list -> list.stream())
                .map(s -> s + "1")
                .collect(Collectors.toList());
        System.out.println(li_2);

        List<Integer> list_3 = new ArrayList<>(List.of(10, 14, 21, 20, 18, 65, 90, 45, 10, 11));
        List<Integer> li_3 = list_3.stream()
                .filter(num -> num >= 20)
                .distinct()
                .sorted()
                .toList();
        System.out.println(li_3);
    }
}
