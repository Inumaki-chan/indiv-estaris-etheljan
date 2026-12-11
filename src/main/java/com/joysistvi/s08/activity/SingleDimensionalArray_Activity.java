
package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Declare an integer array that stores 5 numbers
        int[] numbers = new int[5];

        // Ask the user to enter five numbers
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Display the entered numbers
        System.out.print("\nNumbers entered: ");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Calculate the sum
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Calculate the average
        double average = (double) sum / numbers.length;

        // Find the highest and lowest numbers
        int highest = numbers[0];
        int lowest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > highest) {
                highest = numbers[i];
            }

            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        // Display the results
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        scanner.close();
    }
}
