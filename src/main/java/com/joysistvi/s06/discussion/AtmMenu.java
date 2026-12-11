package com.joysistvi.s06.discussion;

import java.util.Scanner;

public class AtmMenu {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Program that keeps showing the ATM menu until the user chooses to EXIT
        int choice;
        do { // do-while runs the block AT LEAST ONCE, then check the condition at the bottom
            // The menu is INSIDE the loop, so it is shown on every repetition
            System.out.println("\n*** ATM MENU ***");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            // Modern switch expression: it returns a value that we store in 'message'
            // -> means "if the choice matches, give the value"
            // No 'break' needed
            String message = switch (choice) {
                case 1 -> "Check balance selected";
                case 2 -> "Withdraw selected";
                case 3 -> "Deposit selected";
                case 0 -> "Exiting.... Thank you.";
                default -> "Invalid Option";
            };

            System.out.println(message);
            // CONDITION: repeat while the choice is NOT 0 (EXIT). When the user types 0, this becomes false and loop ends.
        } while (choice != 0);

        scanner.close(); // close the scanner

    }
}
