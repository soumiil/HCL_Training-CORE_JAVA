package Lecture_2.Assignments;

import java.util.Scanner;

public class Assignment_1 {
    public static void main(String[] args) {
        String username = "admin";
        String password = "soumil";
    
        boolean isPassTrue = false;
        boolean isUsernameTrue = false;
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String user = sc.nextLine();
        
        if(username.equals(user)) {
            isPassTrue = true;
        }
        System.out.print("Enter password: ");
        
        String pass = sc.nextLine();
        
        if(password.equals(pass)) {
            isPassTrue = true;
        }

        sc.close();


        if(isPassTrue == true && isUsernameTrue == true) {
            System.out.println("TRUE");
        }
    }
    
}
