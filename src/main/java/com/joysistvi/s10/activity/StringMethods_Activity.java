
package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        String sentence = "I am learning Java Programming";
        System.out.println("contains(): " + sentence.contains("Java"));

        String filename = "activity.java";
        System.out.println("endsWith(): " + filename.endsWith(".java"));

        String greeting = "Good Morning!";
        System.out.println("startsWith(): " + greeting.startsWith("Good"));

        String language = "Java Programming";
        System.out.println("indexOf(): " + language.indexOf("P"));

        String name = "   Ethel Estaris   ";
        System.out.println("trim(): " + name.trim());

        String message = "I love Python";
        System.out.println("replace(): " + message.replace("Python", "Java"));

        String word = "HELLO";
        char[] characters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        int age = 23;
        String ageString = String.valueOf(age);
        System.out.println("valueOf(): " + ageString);

        String password1 = "Java123";
        String password2 = "java123";
        System.out.println("equalsIgnoreCase(): " + password1.equalsIgnoreCase(password2));

    }
}
