package Lecture_7.Assignments;

import java.util.*;

public class Q6 {
    public static void main(String[] args) {
        Set<Integer> set= new HashSet<>();
        set.add(1000);
        set.add(1000);
        set.add(1004);
        set.add(1005);
        System.out.println(set);
        System.out.println(set.contains(1000));
    }
}
