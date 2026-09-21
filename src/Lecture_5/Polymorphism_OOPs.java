package Lecture_5;

public class Polymorphism_OOPs {
    public static void main(String[] args) {
        System.out.println(Calculation.add(1, 2));
        System.out.println(Calculation.add(1, 2, 3));
        System.out.println(Calculation.add(1.0, 3.0));

        AnimalPolymorphism animal1 = new AnimalPolymorphism();
        animal1.sound();

        AnimalPolymorphism animal2 = new DogPolymorphism();
        animal2.sound();

        AnimalPolymorphism animal3 = new CatPolymorphism();
        animal3.sound();
    }
}

/*
 * Compile-time polymorphism - method overloading
 *
 * - Same method name, different parameters
 * - Decided at compile time
 * - Also called static polymorphism
 *
 * Runtime polymorphism - method overriding
 *
 * - Parent reference can point to child object
 * - Actual method is decided at runtime
 * - Also called dynamic dispatch
 */

class Calculation {
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }
}

class AnimalPolymorphism {
    void sound() {
        System.out.println("Animal is making a sound");
    }
}

class DogPolymorphism extends AnimalPolymorphism {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class CatPolymorphism extends AnimalPolymorphism {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}
