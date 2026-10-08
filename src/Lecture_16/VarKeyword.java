package Lecture_16;

import java.util.ArrayList;
import java.util.List;

public class VarKeyword {
    public static void main(String[] args) {
        var name = "Rahul";
        var age = 22;
        var salary = 10000.88;
        var names = new ArrayList<>(List.of("Rahul", "Soumil", "Kunal"));
        
        // var age = "Shyam"; -> Compilation error due to duplicate variable
        // age = "Shyam" -> cannot convert from string to int
        // public var num = 23; -> access modifiers are not allowed, only final can be used
        // var con = () -> {}; target type must be functional interface
        // var num = null; -> var type variables cannot be null, they must be initialised
        
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
        System.out.println(names);
    }
}

/**
 * Var is a new feature in java 10.
 * Adds type interference 
 */