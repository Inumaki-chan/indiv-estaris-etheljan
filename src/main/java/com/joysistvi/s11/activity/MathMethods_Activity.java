
package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        // Math.abs() - Returns the positive value of a number.
        // Example: Converts -25 into 25.
        int number = -25;
        System.out.println("Math.abs(): " + Math.abs(number));

        // Math.max() - Returns the larger of two numbers.
        // Example: 45 is greater than 30.
        int num1 = 45;
        int num2 = 30;
        System.out.println("Math.max(): " + Math.max(num1, num2));

        // Math.min() - Returns the smaller of two numbers.
        // Example: 18 is smaller than 35.
        int num3 = 18;
        int num4 = 35;
        System.out.println("Math.min(): " + Math.min(num3, num4));

        // Math.pow() - Raises a number to a specified power.
        // Example: 3 raised to the power of 4 equals 81.
        double base = 3;
        double exponent = 4;
        System.out.println("Math.pow(): " + Math.pow(base, exponent));

        // Math.sqrt() - Returns the square root of a number.
        // Example: The square root of 144 is 12.
        double square = 144;
        System.out.println("Math.sqrt(): " + Math.sqrt(square));

        // Math.round() - Rounds a decimal to the nearest whole number.
        // Example: 8.7 is rounded up to 9.
        double decimal = 8.7;
        System.out.println("Math.round(): " + Math.round(decimal));

        // Math.ceil() - Rounds a decimal up to the next whole number.
        // Example: 6.3 becomes 7.0.
        double value1 = 6.3;
        System.out.println("Math.ceil(): " + Math.ceil(value1));

        // Math.floor() - Rounds a decimal down to the nearest whole number.
        // Example: 9.8 becomes 9.0.
        double value2 = 9.8;
        System.out.println("Math.floor(): " + Math.floor(value2));

        // Math.random() - Generates a random decimal from 0.0 up to, but not including, 1.0.
        // Example: Produces a different random value each time the program runs.
        double randomNumber = Math.random();
        System.out.println("Math.random(): " + randomNumber);

        // Math.exp() - Returns Euler's number (e) raised to a specified power.
        // Example: Calculates e raised to the power of 2.
        double power = 2;
        System.out.println("Math.exp(): " + Math.exp(power));

    }
}

