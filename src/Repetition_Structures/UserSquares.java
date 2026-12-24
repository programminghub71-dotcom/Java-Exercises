package Repetition_Structures;

import java.util.Scanner;

/**This program demonstrate a user controlled
 * for loop.
 * (thus letting the user determines the input of a value)*/
public class UserSquares {
    public static void main(String[] args){
        //loop variable control
        //and maximum value to display
        int number, maxValue;

        System.out.println("I will display a table of " +
                "numbers and their squares.");

        //keyboard input for maximum value display
        Scanner keyboard = new Scanner(System.in);
        System.out.print("How high should I go? ");
        maxValue = keyboard.nextInt();

        //table display
        System.out.println("Number \t Number Squared");
        System.out.println("________________________");
        for (number = 1; number <= maxValue; number++)
            System.out.println(number + "\t\t\t\t" +
                    number * number);

    }
}
