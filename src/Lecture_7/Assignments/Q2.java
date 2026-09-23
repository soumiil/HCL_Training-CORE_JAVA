// package Lecture_7.Assignments;

// import java.util.ArrayList;
// import java.util.List;

// public class Q2 {
//     public static void main(String[] args) {
//         List<Integer> list = new ArrayList<>();
//         list.add(55);
//         list.add(100);
//         list.add(75);
//         list.add(60);

//         int total = 0 ;
//         int max = Integer.MIN_VALUE;
//         int min = Integer.MAX_VALUE;
//         for(Integer i : list) {
//             System.out.println(i);
//             total += i;
//             if(i > max) {
//                 max = i;
//             } else if(i < min) {
//                 min = i;
//             }
//         }

//         System.out.println("average: " + total / list.size());
//         System.out.println("max: " + max);
//         System.out.println("min: " + min);
//     }
// }
