package Lecture_5;

public class Inheritance_OOPs {
    public static void main(String[] args) {
        DogInheritance dog = new DogInheritance();
        dog.display();
        dog.bark();

        PuppyInheritance puppy = new PuppyInheritance();
        puppy.display();
        puppy.bark();
        puppy.play();

        CatInheritance cat = new CatInheritance();
        cat.display();
        cat.meow();

        SmartDogInheritance smartDog = new SmartDogInheritance();
        smartDog.display();
        smartDog.bark();
        smartDog.run();
        smartDog.sayHello();
    }
}

/*
 * Types of Inheritance in Java
 *
 * 1. Single Inheritance
 *    - one parent class and one child class
 *
 * 2. Multilevel Inheritance
 *    - grandparent -> parent -> child
 *
 * 3. Hierarchical Inheritance
 *    - one parent, multiple children
 *
 * 4. Multiple Inheritance
 *    - Java does not allow multiple class inheritance directly
 *    - achieved using interfaces
 *
 * 5. Hybrid Inheritance
 *    - combination of inheritance types
 *    - implemented using interfaces in Java
 */

class AnimalInheritance {
    void display() {
        System.out.println("I am the parent class (Animal)");
    }
}

class DogInheritance extends AnimalInheritance {
    void bark() {
        System.out.println("Dog is barking");
    }
}

class PuppyInheritance extends DogInheritance {
    void play() {
        System.out.println("Puppy is playing");
    }
}

class CatInheritance extends AnimalInheritance {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

interface Pet {
    void run();

}

interface AnimalBehavior {
    void bark();

    default void sayHello() {
        System.out.println("Hello from AnimalBehaviour Interface");
    }
}

class SmartDogInheritance extends AnimalInheritance implements Pet, AnimalBehavior {
    @Override
    public void bark() {
        System.out.println("SmartDog is barking");
    }

    @Override
    public void run() {
        System.out.println("SmartDog is running");
    }
}
