package Lecture_6;

public class ClassNotFoundException {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.driver");
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
