// Classes & Objects - Question 3: MainApp Class
// Author: S08-8511-2024.
// Date: Nov 24, 2025

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student marks: ");
        double marks = scanner.nextDouble();

        Student student = new Student(name, marks);

        
        GradeCalculator calculator = new GradeCalculator();
        String grade = calculator.calculateGrade(marks);

        
        student.displayDetails();
        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
