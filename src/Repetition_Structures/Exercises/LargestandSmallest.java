/*10. Largest and Smallest
Write a program with a loop that lets the user
enter a series of integers. The user should
enter −99 to signal the end of the series.
After all the numbers have been entered,
the program should display the largest and
smallest numbers entered.
*/
package Repetition_Structures.Exercises;

import java.util.Scanner;

public class LargestandSmallest {
    public static void main(String[] args){
        //scanner keyboard input object
        Scanner keyboard = new Scanner(System.in);

        //prompt for series of integers
        System.out.print("Enter a series of integers or " +
                "(-99 to stop it): ");
        int integers = keyboard.nextInt();

        //variable initialization for largest
        //and smallest numbers
        int largest = integers;
        int smallest = integers;

        //iterating through the series of integers
        while (integers != -99){
                //comparing number with largest
                if (integers > largest)
                    largest = integers;

                //comparing number with smallest
                if (integers < smallest)
                    smallest = integers;

                //asking for next number
                System.out.print("Enter a series of integers or " +
                    "(-99 to stop it): ");
                integers = keyboard.nextInt();
        }

        //results display
        System.out.println("The largest number is: " + largest);
        System.out.println("The smallest number is: " + smallest);

    }
}
