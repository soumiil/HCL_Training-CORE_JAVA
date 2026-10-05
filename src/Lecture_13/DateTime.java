package Lecture_13;

import java.time.LocalDate;
import java.time.LocalTime;

public class DateTime {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today);

        LocalDate yesterday = today.minusDays(1);

        if(today.isAfter(yesterday)) {
            System.out.println("Correct");
        }

        LocalTime rightNow = LocalTime.now();
        System.out.println(rightNow);
    }
}
