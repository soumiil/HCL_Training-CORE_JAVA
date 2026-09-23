package Lecture_7;

import java.lang.reflect.Array;
import java.util.*;

public class JavaCollectionFramework {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        System.out.println("ArrayList: " + list);

        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(5);
        set.add(4);
        System.out.println("HashSet: " + set);

        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(1);
        lhs.add(2);
        lhs.add(3);
        lhs.add(5);
        lhs.add(4);
        System.out.println("LinkedHashSet: " + lhs);

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(2);
        ts.add(6);
        ts.add(7);
        System.out.println("TreeSet: " + ts);

        HashMap<String, Integer> map = new HashMap<>();
        map.put("soumil", 21);
        map.put("abhinav", 20);
        map.put("aarul", 18);
        System.out.println("HashMap: " + map);

        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("soumil", 21);
        lhm.put("aarul", 18);
        lhm.put("abhinav", 20);
        System.out.println("LinkedHashMap: " + lhm);

        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("Soumil", 21);
        tm.put("Abhinav", 20);
        tm.put("Aarul", 18);
        System.out.println("TreeMap: " + tm);

        LinkedList<String> ll = new LinkedList<>();
        ll.add("Hello");
        ll.add("Hi");
        ll.addFirst("Hey");
        ll.addLast("Hola");
        System.out.println("Linked list: " + ll);
        ll.removeLast();
        ll.removeFirst();
        System.out.println("Linked list: " + ll);

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        pq.offer(2);
        pq.offer(3);
        pq.offer(1);
        System.out.println("PriorityQueue: " + pq);

        Queue<Integer> qu = new ArrayDeque<>(3);
        qu.add(1); // throws exception (IllegalStateException) if queue is full
        qu.offer(2); // return boolean false if queue is full and element cannot be added

    }
}