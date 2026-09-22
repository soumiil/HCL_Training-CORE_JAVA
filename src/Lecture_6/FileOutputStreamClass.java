package Lecture_6;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamClass {
    public static void main(String[] args) {
        try {
            FileOutputStream output = new FileOutputStream("D:\\e.txt");
            output.write("Hello".getBytes());
            output.close();
            System.out.println("Successfully wrote to the file");
        } catch(IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
} 
