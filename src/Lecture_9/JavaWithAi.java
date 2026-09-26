package Lecture_9;

import java.util.Scanner;

/**
 * prompt:
 * Write a program to design student marks grade system using a constructor and
 * inline function or using super & this keyword and it should print the marks
 * details that has been dynamically taken from user.
 * JavaWithAi
 */
public class JavaWithAi {
	private final String name;
	private final int rollNumber;
	private final int subject1Marks;
	private final int subject2Marks;
	private final int subject3Marks;

	public JavaWithAi(String name, int rollNumber, int subject1Marks, int subject2Marks, int subject3Marks) {
		this.name = name;
		this.rollNumber = rollNumber;
		this.subject1Marks = subject1Marks;
		this.subject2Marks = subject2Marks;
		this.subject3Marks = subject3Marks;
	}

	private String calculateGrade(double average) {
		if (average >= 90) {
			return "A+";
		} else if (average >= 80) {
			return "A";
		} else if (average >= 70) {
			return "B";
		} else if (average >= 60) {
			return "C";
		} else if (average >= 50) {
			return "D";
		}
		return "F";
	}

	private void displayDetails() {
		int total = subject1Marks + subject2Marks + subject3Marks;
		double average = total / 3.0;

		System.out.println("\nStudent Marks Details");
		System.out.println("Name: " + name);
		System.out.println("Roll Number: " + rollNumber);
		System.out.println("Subject 1: " + subject1Marks);
		System.out.println("Subject 2: " + subject2Marks);
		System.out.println("Subject 3: " + subject3Marks);
		System.out.println("Total: " + total + "/300");
		System.out.printf("Average: %.2f%%%n", average);
		System.out.println("Grade: " + calculateGrade(average));
	}

	private static int readMarks(Scanner scanner, String subject) {
		int marks;
		do {
			System.out.print("Enter marks for " + subject + " (0-100): ");
			marks = scanner.nextInt();
			if (marks < 0 || marks > 100) {
				System.out.println("Marks must be between 0 and 100. Try again.");
			}
		} while (marks < 0 || marks > 100);
		return marks;
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter student name: ");
		String name = scanner.nextLine();
		System.out.print("Enter roll number: ");
		int rollNumber = scanner.nextInt();

		int subject1Marks = readMarks(scanner, "Subject 1");
		int subject2Marks = readMarks(scanner, "Subject 2");
		int subject3Marks = readMarks(scanner, "Subject 3");

		JavaWithAi student = new JavaWithAi(name, rollNumber, subject1Marks, subject2Marks, subject3Marks);
		student.displayDetails();
		scanner.close();
	}
}
