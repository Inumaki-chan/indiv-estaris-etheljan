package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {

        // 1. LOGICAL AND OPERATOR (&&) - Event Entry Check
        int age = 20;
        boolean hasValidID = true;

        boolean allowedToEnter = age >= 18 && hasValidID;

        // 2. LOGICAL OR OPERATOR (||) - Class Suspension Check
        boolean isWeekend = false;
        boolean isHoliday = true;

        boolean noClasses = isWeekend || isHoliday;

        // 3. TERNARY OPERATOR (? :) - Pass or Fail Evaluation
        int score = 82;

        String examResult = (score >= 75) ? "Passed" : "Failed";

        // 4. TERNARY OPERATOR (? :) - Larger Number Comparison
        int num = 45;
        int num2 = 78;

        int largerNumber = (num > num2) ? num : num2;


        // DISPLAY OUTPUT - ACTIVITY DASHBOARD
        System.out.println("==================================================");
        System.out.println("        JAVA OPERATORS ACTIVITY DASHBOARD         ");
        System.out.println("==================================================");

        System.out.println();

        System.out.println("[1] EVENT ACCESS CHECK (Logical AND &&)");
        System.out.println("    Age              : " + age);
        System.out.println("    Has Valid ID     : " + hasValidID);
        System.out.println("    Access Status    : " +
                (allowedToEnter ? "Allowed to enter event" : "Access denied"));

        System.out.println();

        System.out.println("[2] CLASS SCHEDULE CHECK (Logical OR ||)");
        System.out.println("    Is Weekend       : " + isWeekend);
        System.out.println("    Is Holiday       : " + isHoliday);
        System.out.println("    Class Status     : " +
                (noClasses ? "No classes today" : "There are classes today"));

        System.out.println();

        System.out.println("[3] EXAM EVALUATION (Ternary Operator ? :)");
        System.out.println("    Student Score    : " + score);
        System.out.println("    Final Remark     : " + examResult);

        System.out.println();

        System.out.println("[4] NUMBER COMPARISON (Ternary Operator ? :)");
        System.out.println("    First Number     : " + num);
        System.out.println("    Second Number    : " + num2);
        System.out.println("    Larger Number    : " + largerNumber);

        System.out.println();
        System.out.println("==================================================");

    }
}
