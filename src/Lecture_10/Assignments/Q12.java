// package Lecture_10.Assignments;

// import java.util.function.Consumer;

// public class Q12 {
//     public static void main(String[] args) {
//         Employee emp = new Employee("Amit", 31, 80000d);
//         Consumer<Employee> con = (e) -> System.out.println(e.toString());
//         con.accept(emp);
//     }
// }   

// class Employee {
//     String name;
//     int age;
//     Double salary;

//     Employee(String name, int age, Double salary) {
//         this.name = name;
//         this.age = age;
//         this.salary = salary;
//     }

//     @Override
//     public String toString() {
//         return "Name: " + this.name + " Age: " + this.age + " Salary: " + this.salary;
//     }
// }
