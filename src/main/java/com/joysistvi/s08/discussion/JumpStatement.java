package com.joysistvi.s08.discussion;

public class JumpStatement {

    public static void main(String[] args) {
        // Mini-Activity: Print the first five positive even numbers


//        for (int i = 1; i < 11; i++) {
//            // even numbers
//            if (i % 2 == 0) {
//                System.out.println(i);
//            }
//
//        }

        for (int i = 0; i < 11; i++) {
            // even numbers
            if (i == 0 || i % 2 != 0) {
                continue;
            }
            System.out.println(i);

        }

//        for (int i = 2; i < 11; i+=2) {
//            // even numbers
//            System.out.println(i);
//
//        }

//        for (int i = 2; i < 11; i++) {
//            // even numbers
//            System.out.println(i++);
//
//        }




        // continue -> skip the current iteration
//        for (int i = 0; i < 11; i++) {
//
//            if (i == 3) {
//                continue;
//            }
//
//            if (i == 6) {
//                continue;
//            }
//
//            if (i == 9) {
//                continue;
//            }
//
//            System.out.println(i);
//        }
        // 3 6 9
    }
}
