package com.joysistvi.s05.discussion;

public class IfStatement {

    public static void main(String[] args) {

        // Program that identifies the equivalent remarks of a grade

        int grade = 75;

        String remark = "";

        if (grade >= 90) { // 90 - 100
            remark = "A";
        } else if (grade > 80){ // 80 - 89
            remark = "B";
        } else if (grade >= 75) { // 75 - 79
            remark = "C";
        } else {
            remark = "F"; // 74 below
        }

        System.out.println("Remark: " + remark);






    }
}

/*
// Find the Maximum of two numbers
    int num = 50, num2 = 24;

    int max = (num > num2) ? num : num2;
    System.out.println(max);


    // simple if

        // Identify if the number is positive or negative
        int x = -100;
        //String result = (x > 0) ? "Positive" : "Negative";

        //System.out.println(result + " Number");


        String result = "";
        if (x < 0) {
            result = "Negative";
        } else {
            result = "Positive";
        }

        System.out.println(result + " Number");

                // Find the Maximum of two numbers
//        int num = 50, num2 = 51;
//        int x = 0;
//        if (num > num2) {
//            x = num;
//        } else {
//            x = num2; // x = 51
//        }
//
//        System.out.println(x);
 */
