package com.joysistvi.s05.activity;

// Program that identifies the age category of a given age
public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        // Declare and initialize the age with a sample value
        // Change this value to test the other branches (try -5, 105, 15, 65)
        int age = 80;

        // Extra variable used only by the nested if
        boolean hasSeniorId = false;

        // Variable that will store the result (the category)
        // Declared outside the if statements so we can use it after the ladder
        String category;
        String discount = ""; // only used when category is Senior

        // Display the header
        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY         ");
        System.out.println("=========================================");

        // STEP 1: Validate the age first
        // || means only ONE side needs to be true
        // The age is invalid if it is below 0 OR above 100
        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            System.out.println("=========================================");

            // return ends the main method immediately,
            // so the categorizing code below will NOT run
            return;
        }

        // STEP 2: Categorize the age using an if-else-if ladder
        // We only reach this part if the age is valid (0 to 100)
        // Java checks from TOP to BOTTOM and stops at the first TRUE condition
        if (age <= 2) {
            // 0 to 2 (no need to check "age >= 0", it was already validated above)
            category = "Baby";


        } else if (age <= 12) {
            // We only reach this line if age > 2, so this covers 3 to 12
            category = "Child";
        } else if (age <= 19) {
            // age > 12, so this covers 13 to 19
            category = "Teenager";
        } else if (age <= 29) {
            // age > 19, so this covers 20 to 29
            category = "Young Adult";
        } else if (age <= 59) {
            // age > 29, so this covers 30 to 59
            category = "Adult";
        } else {
            // Everything left is 60 to 100 (100 is the maximum, validated earlier)
            category = "Senior";

            // Nested If:
            if (hasSeniorId) {
                discount = "20% Senior Discount";
            } else {
                discount = "No discount (Senior ID required)";
            }
        }

        // STEP 3: Display the output using the stored result
        System.out.println("Age      : " + age);
        System.out.println("Category : " + category);
        // The discount line is shown for Seniors only,  for other categories, we leave discount as empty
        if (category.equals("Senior")) {
            System.out.println("Discount: " + discount);
        }
        System.out.println("=========================================");
    }
}