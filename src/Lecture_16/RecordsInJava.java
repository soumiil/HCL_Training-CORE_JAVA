package Lecture_16;

public class RecordsInJava {
    record Student(int id, String name, double marks) {
        public boolean isPassed() {
            return marks > 40;
        }
    }

    public static void main(String[] args) {
        Student st = new Student(101, "Soumil", 75);
        System.out.println(st.isPassed());
    }
}
