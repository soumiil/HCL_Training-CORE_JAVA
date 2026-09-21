// package Lecture_3.Assignment;

// public class Q2 {
//     public static void main(String[] args) {
//         Student2 st1 = new Student2("Soumil", 20, "JAVA", 100);
//         Student2 st2 = new Student2("Rohan", 25, "JAVA Full stack", 90);
//         st1.display();
//         st2.display();
//     }
// }

// class Student2 {
//     String name;
//     int rollNumber;
//     String course;
//     double marks;

//     Student2(String name, int rollNumber, String course, double marks) {
//         this.name = name;
//         this.marks = marks;
//         this.rollNumber = rollNumber;
//         this.course = course;
//     }

//     void display() {
//         System.out.println(this.toString());
//     }

//     @Override
//     public String toString() {
//         return "Name: " + this.name + "\nRoll Number: " + this.rollNumber + "\nCourse: " + this.course + "\nMarks: "
//                 + this.marks;
//     }
// }