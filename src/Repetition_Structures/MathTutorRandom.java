package Repetition_Structures;

import java.util.Random;
import java.util.Scanner;

/**This program demonstrates the Random class*/
public class MathTutorRandom {
    public static void main(String[] args){
        //scanner keyboard object
        Scanner keyboard = new Scanner(System.in);

        //random class object
        Random randomNumbers = new Random();

        //get two random numbers
        int number1 = randomNumbers.nextInt(100);
        int number2 = randomNumbers.nextInt(100);

        //display an addition problem
        System.out.println("What is the answer to the " +
                "following problem?");
        System.out.print(number1 + " + " + number2 + " = ? ");

        //calculate the answer
        int sum = number1 + number2;

        //get user answer
        int userAnswer = keyboard.nextInt();

        //results display
        if (userAnswer == sum)
            System.out.println("Correct!");
        else
            System.out.println("Sorry, wrong answer. " +
                    "The correct answer is " + sum);
    }
}
