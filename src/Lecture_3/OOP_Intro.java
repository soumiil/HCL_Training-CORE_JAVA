package Lecture_3;

import java.util.Scanner;

public abstract class OOP_Intro {
    public static void main(String[] args) {
        Student student = new Student();

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        sc.close();

        student.name = name;
        student.rollNumber = rollNumber;
        student.course = course;
        student.marks = marks;

        student.display();
    }
}

class Student {
    String name;
    int rollNumber;
    String course;
    double marks;

    void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Name: " + this.name + "\nRoll Number: " + this.rollNumber + "\nCourse: " + this.course + "\nMarks: "
                + this.marks;
    }
}

