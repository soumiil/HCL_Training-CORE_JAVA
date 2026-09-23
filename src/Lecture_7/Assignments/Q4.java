// package Lecture_7.Assignments;

// import java.util.*;

// public class Q4 {
//     public static void main(String[] args) {
//         LinkedList<Task> taskList = new LinkedList<>();
//         for (int i = 0; i < 5; i++) {
//             taskList.addLast(new Task("Task " + i, false));
//         }
//         taskList.addFirst(new Task("Task: "+100, false));
//         Task t = taskList.get(2);
//         t.completed = true;

//         System.out.println(taskList);

//         for(int i=0; i<taskList.size(); i++) {
//             if(taskList.get(i).completed == true) {
//                 taskList.remove(i);
//             }   
//         }

//         System.out.println(taskList);
//     }
// }

// class Task {
//     String desc;
//     boolean completed;

//     Task(String desc, boolean completed) {
//         this.desc = desc;
//         this.completed = completed;
//     }

//     @Override
//     public String toString() {
//         return "[" + this.desc + " " + this.completed + " ]";
//     }
// }
