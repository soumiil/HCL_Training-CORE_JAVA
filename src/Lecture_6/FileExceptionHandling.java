package Lecture_6;

import java.io.FileInputStream;

public class FileExceptionHandling {
    public static void main(String[] args) {
        try {
            FileInputStream fis = new FileInputStream("D:\\a.txt");
            fis.close();
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
