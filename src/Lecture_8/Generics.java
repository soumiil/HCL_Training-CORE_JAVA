package Lecture_8;

import java.util.*;

public class Generics {
    public static <T extends Comparable<T>> void getMax(T a, T b) {
        if (a.compareTo(b) > 0) {
            System.out.println(a + " is greater than " + b);
        } else {
            System.out.println(b + " is greater than " + a);
        }
    }

    public static void main(String[] args) {
        // ArrayList<Object> list = new ArrayList<>();
        // list.add(114);
        // list.add("hello");
        // list.add(true);

        // String[] arr = new String[3];
        // arr[0] = (String) list.get(0);
        // arr[1] = (String) list.get(1);
        // arr[2] = (String) list.get(2);

        // GenericClass_1 gc = new GenericClass_1();
        // gc.add(1);
        // gc.add("hello");
        // gc.add(2);

        // for (int i = 0; i < gc.arr.size(); i++) {
        // Integer it = (Integer) gc.get(i);
        // System.out.println(++it);
        // }

        // ---------------------------------------- //

        GenericClass_2<String, Integer> gc2_1 = new GenericClass_2<>("Hello", 10);
        GenericClass_2<Integer, String> gc2_2 = new GenericClass_2<>(10, "Hello");
        gc2_1.display();
        gc2_2.display();

        getMax(20, 10);
    }
}

class GenericClass_1 {
    ArrayList<Object> arr = new ArrayList<>();

    public Object get(int i) {
        return arr.get(i);
    }

    public void add(Object o) {
        arr.add(o);
    }
}

class GenericClass_2<T, U> {
    T data1;
    U data2;

    static int count = 0;

    GenericClass_2(T data1, U data2) {
        this.data1 = data1;
        this.data2 = data2;
        count++;
    }

    public void display() {
        System.out.println(this.data1 + " " + this.data2);
    }

    public void genericMethod(T element) {
        System.out.println(element.getClass().getName());
    }
}