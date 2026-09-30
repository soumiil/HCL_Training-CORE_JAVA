package Lecture_11.Assignments;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Q13 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(10, 100, 1, 20, 30));
        
        Optional<Integer> maxElem = list.stream().max(Comparator.naturalOrder());
        System.out.println(maxElem.get());

        Optional<Integer> minElem = list.stream().min(Comparator.naturalOrder());
        System.out.println(minElem.get());
    }
}
