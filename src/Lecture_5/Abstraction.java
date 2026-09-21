package Lecture_5;

import java.util.Scanner;

public class Abstraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        Fan fan = new FanAccess();
        do {
            System.out.print("Enter option (1 -> ON, 2 -> OFF, 3 -> Exit): ");
            n = sc.nextInt();
            switch (n) {
                case 1:
                    fan.turnOn();
                    break;
                case 2:
                    fan.turnOff();
                    break;
                default:
                    System.exit(1);
                    break;
            }
        } while (n != 3);
        sc.close();
    }
}

abstract class Fan {
    abstract void turnOn();

    abstract void turnOff();
}

class FanAccess extends Fan {
    @Override
    void turnOn() {
        System.out.println("Fan turned on");
    }

    @Override
    void turnOff() {
        System.out.println("Fan turned off");
    }
}