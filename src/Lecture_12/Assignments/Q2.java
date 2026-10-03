package Lecture_12.Assignments;

import java.util.*;
import java.util.stream.Collectors;

public class Q2 {
    public static void main(String[] args) {
        List<Student> stuList = new ArrayList<>(List.of(
                new Student("Amit", 65.0),
                new Student("Roshan", 52.0),
                new Student("Harry", 90.0),
                new Student("Raj", 33.0)));

        List<Student> above60 = stuList.stream()
                .filter(student -> student.marks > 60)
                .collect(Collectors.toList());

        System.out.println("Students above 60 marks: " + above60);

        Double averageMarks = stuList.stream()
                .mapToDouble(stu -> stu.marks)
                .average()
                .orElse(0.0);

        System.out.println("Average Marks: " + averageMarks);

        Optional<Student> highestScorer = stuList.stream()
        .max((s1, s2) -> Double.compare(s1.marks, s2.marks));

        highestScorer.ifPresentOrElse(student -> System.out.println("Highest Scorer: " + student), () -> System.out.println("No highest Scorer"));
    }
}

class Student {
    String name;
    Double marks;

    public Student(String name, Double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", marks=" + marks + "]";
    }

    
}