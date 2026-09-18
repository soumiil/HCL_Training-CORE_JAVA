package Lecture_3;

public class TypesOfConstructors {
    public static void main(String[] args) {

        DefaultConstructor dc = new DefaultConstructor();
        dc.display();

        ParametertisedConstructor pc = new ParametertisedConstructor("Soumil", 20);
        pc.display();

        CopyConstructor cc1 = new CopyConstructor("Soumil", 20);
        CopyConstructor cc2 = cc1;
        cc2.display();
    }
}

class DefaultConstructor {
    String name;
    int age;

    void display() {
        System.out.println("Default Constructor: " + this.name + " " + this.age);
    }
}

class ParametertisedConstructor {
    String name;
    int age;

    ParametertisedConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Parameterised Constructor: " + this.name + " " + this.age);
    }
}

class CopyConstructor {
    String name;
    int age;

    CopyConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Copy Constructor: " + this.name + " " + this.age);
    }
}