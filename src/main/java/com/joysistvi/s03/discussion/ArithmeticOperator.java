package com.joysistvi.s03.discussion;

public class ArithmeticOperator {

    public static void main(String[] args) {
        // + - * / % modulu / modulus
        // concat

        int x = 20;
        int y = 45;
        int sum = x + y;

        /*
        System.out.println("The sum of the two numbers is " + sum);

        System.out.println(x + y);
        System.out.println(x - y);
        System.out.println(x * y);
        System.out.println(y / x);
        System.out.println(y % x);
        */

        // Print Formatted
        /*
            %s -> String
            %d -> Integer
            %f -> Floating-point
         */
        String name = "Winter";
        int age = 30;
        float grade = 70.56565f;
        System.out.printf("Hi %s, age %d, grade: %.1f", name, age, grade);
    }
}
