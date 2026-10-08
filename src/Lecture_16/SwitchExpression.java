package Lecture_16;

public class SwitchExpression {
    public static void main(String[] args) {
        // int day = 2;
        // String result;

        // switch (day) {
        // case 1:
        // result = "Monday";
        // break;
        // case 2:
        // result = "Tuesday";
        // break;
        // case 3:
        // result = "Friday";
        // break;
        // default:
        // result = "Invalid Day";
        // }

        // System.out.println(result);

        // int day = 1;
        // String result = switch (day) {
        //     case 1 -> "Monday";
        //     case 2 -> "Tuesday";
        //     case 3 -> "Wednesday";
        //     default -> "Invalid Day";
        // };

        // System.out.println(result);


        int marks = 85;

        String result = switch (marks / 10) {
            case 10, 9, 8 -> {
                System.out.println("Excellent Performance");
                yield "Grade A";
            }

            case 7 -> {
                yield "Grade B";
            }

            case 6 -> {
                yield "Grade C";
            }

            default -> {
                yield "Fail";
            }
        };

        System.out.println(result);
    }
}
