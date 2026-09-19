package Lecture_4;

public class ThisKeyword {
    public static void main(String[] args) {
        // Student st = new Student("xyz");
        // st.display();

        // new ThisWithCurrentClassConstructor();

        // new PassCurrentClassInstanceAsParameter();

        new PassCurrentClassInstanceAsParameterToConstructor(20);
    }
}

// this keyword
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println(this.name);
    }
}

// this with current class constructor
class ThisWithCurrentClassConstructor {

    ThisWithCurrentClassConstructor() {
        System.out.println("Constructor initiated");
        this(4);
    }

    ThisWithCurrentClassConstructor(int r) {
        this("soumil");
        System.out.println("Contructor 2 initiated " + r);
    }

    ThisWithCurrentClassConstructor(String s) {
        System.out.println("Constructor 3 initiated " + s);
    }
}

class PassCurrentClassInstanceAsParameter {

    PassCurrentClassInstanceAsParameter() {
        m1();
    }

    void m1() {
        m2(this);
        System.out.println("Method 1");
    }

    void m2(PassCurrentClassInstanceAsParameter p) {
        System.out.println("Method 2 " + p.getClass().getName());
    }
}

class PassCurrentClassInstanceAsParameterToConstructor {
    int rollNumber;

    PassCurrentClassInstanceAsParameterToConstructor(int rollNumber) {
        this.rollNumber = rollNumber;
        display(this);
    }

    void display(PassCurrentClassInstanceAsParameterToConstructor p){
        System.out.println(p.rollNumber);
    }
}