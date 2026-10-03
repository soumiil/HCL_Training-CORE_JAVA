package Lecture_12.Assignments;

import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        List<Employee> empList = new ArrayList<>(List.of(
                new Employee("Soumil", 50000.0),
                new Employee("Shivam", 40000.0),
                new Employee("Rahul", 60000.0),
                new Employee("Raj", 30000.0)));

        List<String> list = empList.stream()
                .filter(e -> e.salary >= 50000.0)
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .map(e -> e.name)
                .toList();

        System.out.println(list);
    }
}

class Employee {
    String name;
    Double salary;

    Employee(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }
}