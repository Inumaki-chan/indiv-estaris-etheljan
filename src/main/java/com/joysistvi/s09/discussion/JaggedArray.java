package com.joysistvi.s09.discussion;

import java.util.Scanner;

// A jagged array (also called a ragged array or irregular array) is an array of arrays where each inner array ("row") can have a different length.
public class JaggedArray {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // FIXED for 2 rows and EVERY row has 4 columns
        //String[][] planets = new String[2][4];

        String[][] groups = new String[2][];

        // Give each row its own size
        groups[0] = new String[4];
        groups[1] = new String[2];


        for (int row = 0; row < groups.length; row++) { // outer loop
            for (int column = 0; column < groups[row].length; column++){ // inner loop

                System.out.print("Enter group[" + row + "][" + column + "]: ");
                groups[row][column] = scanner.nextLine();
            }

            System.out.println();
        }


        System.out.println("\nTraversing a multi-dimensional array using nested for each loop");
        for (String[] row : groups) {
            for (String column : row) {
                System.out.println(column);
            }
            System.out.println();
        }
    }
}
