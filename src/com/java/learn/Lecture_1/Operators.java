package com.java.learn.Lecture_1;

public class Operators {
    public static void main(String[] args) {
        int x = 10;
        int y = 5;

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(x / y);
        System.out.println(x % y);

        // pre increment / decrement
        int z = 5;
        ++z;
        System.out.println(z);
        --z;
        System.out.println(z);
        
        // post increment / decrement
        int b = 10;
        b++;
        System.out.println(b);
        b--;
        System.out.println(b);

        z += 10;
        System.out.println(z);

        z -= 2;
        System.out.println(z);

        z /= 2;
        System.out.println(z);

        z *= 1;
        System.out.println(z);

        // relational
        
    }
}
