package Lecture_13.Assignments;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Q1 {
    public static void main(String[] args) {
        List<Employee> li = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            Employee e = new Employee("Name" + i, "200" + i + "-" + "0" + i + "-" + "0" + i, 100);
            System.out.println(e.name);
            System.out.println(e.joiningDate);
            System.out.println(e.salary);
            li.add(e);
        }

        for (Employee e : li) {
            LocalDate joiningDate = LocalDate.parse(e.joiningDate);
            Period p = Period.between(joiningDate, LocalDate.now());
            System.out.println(p.getYears() + " Year " + p.getMonths() + " Month " + p.getDays() + " Day(s)");
        }

    }
}

class Employee {
    String name;
    String joiningDate;
    double salary;

    Employee(String name, String joiningDate, double salary) {
        this.name = name;
        this.joiningDate = joiningDate;
        this.salary = salary;
    }
}