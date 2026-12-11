package com.joysistvi.s02.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = true;
        char middleInitial = 'B';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float price = 10.56789F;
        double price2 = 69.4958764957694;
        String firstName = "Jareth";
        String lastName = "Ronquillo";

        System.out.println(isActive);

        // Expected Output: Ronquillo, Jareth B.
        System.out.println("Full Name: " + lastName + ", " + firstName + " " + middleInitial + '.');

        // concatenation(+) -> is the process of joining two or more strings together
    }
}
