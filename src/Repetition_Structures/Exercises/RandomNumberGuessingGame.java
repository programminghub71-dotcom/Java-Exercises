/*17. Random Number Guessing Game
Write a program that generates a random number and
asks the user to guess what the number is.
If the user’s guess is higher than the random number,
the program should display “Too high, try again.”
If the user’s guess is lower than the random number,
the program should display “Too low, try again.”
The program should use a loop that repeats until the
user correctly guesses the random number.*/

package Repetition_Structures.Exercises;

import java.util.Random;
import java.util.Scanner;

public class RandomNumberGuessingGame {
    public static void main(String[] args){
        int number;

        //creating a random object
        Random randomNumbers = new Random();

        //scanner input object
        Scanner keyboard = new Scanner(System.in);

        //generating random number
        int randomNumber = randomNumbers.nextInt(100) + 1;

        //loop condition
        while (true){
            //guessing number
            System.out.print("Guess a number: ");
            number = keyboard.nextInt();

            if (number > randomNumber){
                System.out.println("Too high, try again.");
            } else if (number < randomNumber) {
                System.out.println("Too low, try again.");
            }
            else{
                System.out.println("Correct.!");
                break;
            }
        }
    }
}
