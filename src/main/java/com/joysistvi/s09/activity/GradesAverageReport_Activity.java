
package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get the number of students and subjects
        System.out.print("Enter number of students: ");
        int numStudents = input.nextInt();

        System.out.print("Enter number of subjects: ");
        int numSubjects = input.nextInt();

        input.nextLine(); // Consume newline

        // Declare arrays
        String[] studentNames = new String[numStudents];
        String[] subjectNames = new String[numSubjects];
        double[][] grades = new double[numStudents][numSubjects];

        // Input subject names
        System.out.println("\nEnter subject names:");

        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjectNames[i] = input.nextLine();
        }

        // Input student names and grades
        for (int i = 0; i < numStudents; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = input.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int j = 0; j < numSubjects; j++) {
                System.out.print(subjectNames[j] + ": ");
                grades[i][j] = input.nextDouble();
            }

            input.nextLine(); // Consume newline
        }

        // Display Grades Report
        System.out.println("\nGrades Report");

        // Print table header
        System.out.printf("%-15s", "Student");

        for (int j = 0; j < numSubjects; j++) {
            System.out.printf("%-15s", subjectNames[j]);
        }

        System.out.printf("%-10s%n", "Average");

        // Print student grades and averages
        for (int i = 0; i < numStudents; i++) {

            double sum = 0;

            System.out.printf("%-15s", studentNames[i]);

            for (int j = 0; j < numSubjects; j++) {
                System.out.printf("%-15.2f", grades[i][j]);
                sum += grades[i][j];
            }

            double average = sum / numSubjects;

            System.out.printf("%-10.2f%n", average);
        }

        input.close();
    }
}
