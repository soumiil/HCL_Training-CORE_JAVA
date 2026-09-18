package Lecture_3.Assignment;

public class Q2 {
    public static void main(String[] args) {
        Student st1 = new Student("Soumil", 20, "JAVA", 100);
        Student st2 = new Student("Rohan", 25, "JAVA Full stack", 90);
        st1.display();
        st2.display();
    }
}

class Student {
    String name;
    int rollNumber;
    String course;
    double marks;

    Student(String name, int rollNumber, String course, double marks) {
        this.name = name;
        this.marks = marks;
        this.rollNumber = rollNumber;
        this.course = course;
    }

    void display() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Name: " + this.name + "\nRoll Number: " + this.rollNumber + "\nCourse: " + this.course + "\nMarks: "
                + this.marks;
    }
}