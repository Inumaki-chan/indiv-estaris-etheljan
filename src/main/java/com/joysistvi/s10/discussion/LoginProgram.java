package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "jronquillo@joysistvi.edu.ph";
        String registeredPassword = "jarethpogi123";

        System.out.println("=== LOGIN ===");

        boolean isLoggedIn = false;
        int maxAttemtps = 3;

        // The loop runs at most 3 times
        for (int attempt = 1; attempt <= maxAttemtps; attempt++){
            System.out.print("Enter email: ");
            String email = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
                System.out.println("Login successful. Welcome to CodeGo");
                isLoggedIn = true;
                break; // stop the loop, no more attempts needed
            } else {
                System.out.println("Invalid email or password.");

                // show the attempts left only if there are any
                int remaining = maxAttemtps - attempt;

                if (remaining <= 2) {
                    System.out.println("\nAttempts left: " + remaining);
                }
            }
        }

        // If the flag is still false, all 3 attempts failed
        if (!isLoggedIn) {
            System.out.println("Too many failed attempts. Account locked.");
        }

        scanner.close();

    }
}
