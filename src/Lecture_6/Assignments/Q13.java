// package Lecture_6.Assignments;

// import java.io.FileInputStream;
// import java.io.FileNotFoundException;
// import java.io.IOException;

// public class Q13 {
//     public static void multipleExec() throws IOException, FileNotFoundException {
//         try {
//             FileInputStream fis = new FileInputStream("D:\\a.txt");
//             fis.close();
//         } catch (FileNotFoundException e) {
//             System.out.println(e);
//         } catch (IOException e) {
//             System.out.println(e);
//         }
//     }

//     public static void singleExcep() {
//         int a = 100, b = 0;
//         if (b == 0) {
//             throw new ArithmeticException();
//         } else {
//             System.out.println(a / b);
//         }
//     }

//     public static void main(String[] args) throws IOException, FileNotFoundException {
//         multipleExec();
//         singleExcep();
//     }
// }
