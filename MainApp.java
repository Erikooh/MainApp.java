// Classes & Objects - Question 3: MainApp Class
// Author: S08-8511-2024.
// Date: Nov 24, 2025

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accept user input
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student marks: ");
        double marks = scanner.nextDouble();

        // Create Student object
        Student student = new Student(name, marks);

        // Use GradeCalculator to compute grade
        GradeCalculator calculator = new GradeCalculator();
        String grade = calculator.calculateGrade(marks);

        // Display student details and grade
        student.displayDetails();
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
