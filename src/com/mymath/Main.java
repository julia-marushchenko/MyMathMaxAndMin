/**
 *  Java program to demonstrate how to find maximum and minimum values out of two with Math class.
 */

package com.mymath;

/**
 *  Main class.
 */
public class Main {

    // Main class to start java program.
    public static void main(String[] args) {

        // Creating int variables.
        int number = Math.min(3, 5);
        int number1 = Math.max(3, 5);

        // Printing result numbers.
        System.out.println(number); // Output: 3
        System.out.println(number1); // Output: 5

        // Creating double variables.
        double number3 = Math.min(3.0, 5.8);
        double number4 = Math.max(3.0, 5.8);

        // Printing result numbers.
        System.out.println(number3); // Output: 3.0
        System.out.println(number4); // Output: 5.8

    }
}