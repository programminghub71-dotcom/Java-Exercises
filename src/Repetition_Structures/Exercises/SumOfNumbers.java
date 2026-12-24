/*1. Sum of Numbers
Write a program that asks the user for a positive nonzero
integer value. The program should use a loop to get
the sum of all the integers from 1 up to the number entered.
For example, if the user enters 50,
the loop will find the sum of 1, 2, 3, 4, . . . 50.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

/**This program calculates the sum of numbers*/
public class SumOfNumbers {
    public static void main(String[] args){
        //declaring sum and
        //positive non zero integer(whole numbers)
        int sum, positiveNonZeroInteger;

        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //asking user for number entered
        System.out.print("Enter a positive non-zero integer: ");
        positiveNonZeroInteger = keyboard.nextInt();

        //setting accumulator to zero
        sum = 0;

        //loop condition
        for (int count = 1; count <= positiveNonZeroInteger;
             count++)
            //adding sum to number
            sum += count;

        //display results
        System.out.println("The sum of " +
                positiveNonZeroInteger + " is " + sum);
    }
}
