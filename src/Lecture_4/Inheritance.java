package Lecture_4;

public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.display();
        dog.display1();
    }
}

class Animal {
    void display() {
        System.out.println("I am super class");
    }
}

class Dog extends Animal {
    Dog() {
        super.display();
    }

    void display1() {
        System.out.println("I am child class");
    }
}
