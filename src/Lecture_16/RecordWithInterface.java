package Lecture_16;

import java.util.List;

interface Printable {
    void print();
}

record Student(int id, String name) implements Printable {
    @Override
    public void print() {
        System.out.println(id + " " + name);
    }
}

public class RecordWithInterface {
    public static void main(String[] args) {
        Student s = new Student(101, "Soumil");
        s.print();

        List<Student> students = List.of(
            new Student(100, "Arun"),
            new Student(101, "Amit"),
            new Student(102, "Aman")
        );

        for(Student st : students) {
            System.out.println(st.id() + " " + st.name());
        }
    }
}
